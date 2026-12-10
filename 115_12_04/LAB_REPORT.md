# 第九週實驗報告：抽象類別與介面（115_12_04）

姓名：陳俊彰　學號：A114222002
GitHub：https://github.com/114222002/115_1_Java/tree/main/115_12_04

## 環境

- JDK：Temurin 21.0.13.1（`java -version`、`javac -version` 都是 21）。
- `java-09/src`：starter 12 檔，加上課後作業 2 檔與選做 1 檔，共 15 檔。`java-09/examples`：三個範例共 9 個 Java 檔，和 src 分開編譯。
- 編譯實驗在 `experiments/` 副本做，AI 審查在 `ai-check/` 副本做，一次只改一處，記錄後丟棄；依老師要求這兩個資料夾不提交。投影片的診斷訊息是用 JDK 22 跑的，我用 JDK 21 跑，字句相同。
- 本資料夾中另外的 `AbstractClassDoemom`、`InterfaceDemo`、`homework` 是課堂上依老師指示放的 IDEA 練習專案，不屬於本報告。

## 範例一｜抽象類別 Parcel

預測：書籍 60 + 3 × 10 = 90 元，藥品 60 + 3 × 25 = 135 元。兩件一樣重，運費不同，差別來自 `ratePerKg()`。`books` 的宣告型態是 Parcel，實際類別是 NormalParcel。`fee()` 寫在 Parcel，`ratePerKg()` 依實際物件執行子類別的版本。

```text
書籍 3公斤 運費=90元
藥品 3公斤 運費=135元
```

編譯實驗（experiments 副本）：

| 改一處 | 預測 | 實際第一個診斷 |
|---|---|---|
| 取消註解 `new Parcel("未分類", 1)` | 不能建立抽象類別的物件 | `Parcel is abstract; cannot be instantiated` |
| 刪掉 ExpressParcel 的 `ratePerKg()` | 編譯錯誤，漏覆寫抽象方法 | `ExpressParcel is not abstract and does not override abstract method ratePerKg() in Parcel` |

第二個實驗就是抽象方法的價值：忘了交代費率時，編譯器直接抓出來。

## 範例二｜介面 Weighable

預測四行：行李箱 4 + 6 + 3 = 13 公斤；貓 5 公斤；`咪咪：喵～`；用 Weighable 變數讀到同一隻貓 5 公斤。`weigh` 的參數型態是 Weighable，所以行李箱和貓都能傳進去；在 `weigh` 裡面不能呼叫 `pack` 或 `meow`，因為介面裡沒有宣告它們。

```text
行李箱 重量=13公斤
貓 重量=5公斤
咪咪：喵～
同一隻貓用 Weighable 變數讀取：5公斤
```

| 改一處 | 預測 | 實際第一個診斷 |
|---|---|---|
| 取消註解 `item.meow()` | 編譯錯誤，Weighable 沒有 meow | `cannot find symbol`（location: variable item of type Weighable） |
| 取消註解 `weigh("包裹", new NormalParcel(...))` | 編譯錯誤，包裹沒宣告 implements | `incompatible types: NormalParcel cannot be converted to Weighable` |
| 拿掉 Suitcase `getWeight()` 的 public | 編譯錯誤，介面方法是 public，不能變小 | `getWeight() in Suitcase cannot implement getWeight() in Weighable`（attempting to assign weaker access privileges; was public） |

包裹也有 `getWeight()`，但沒有宣告 `implements Weighable` 就不算。Java 看的是有沒有宣告實作，不是方法名稱剛好一樣。

## A｜第八週基準

- `Rover rover = new HeavyRover(20, 0); rover.execute(1);`：宣告型態是 Rover，實際物件是 HeavyRover，探索產量由 HeavyRover 的 `exploreYield()` 決定（3 份）。
- 一般車和重型車各跑 `{1, 1, 2}`：一般車會讀到第 3 個指令。重型車探索兩次後已有 6 份，達標停止，不讀掃描。
- 起始碼的 CompareMissions：一般車 6/5/3、讀 3 步；重型車 8/6/2、讀 2 步、略過 1。SampleReportDemo 只印「尚未完成」。

## B｜抽象 Rover（TODO 1–2）

```java
// TODO 1｜StandardRover.java
@Override
protected int exploreYield() {
    return 2;
}

// TODO 2｜Rover.java（只列改動）
public abstract class Rover implements SampleSource {   // implements 是 TODO 3b
    ...
    protected abstract int exploreYield();
}
```

- 先做 TODO 1 再做 TODO 2：如果先把 Rover 改成抽象，StandardRover 還沒覆寫，馬上會出現「StandardRover is not abstract and does not override abstract method exploreYield() in Rover」。
- 做完 TODO 1 時結果和 A 段一樣，但那時 Rover 還有預設 2，不能證明覆寫有被用到；改成抽象後還能編譯，才證明 StandardRover 確實交代了產量。

一次探索的追蹤（`new StandardRover(20, 0)` 執行 `execute(1)`）：

| 步驟 | 執行的程式 | 在哪個類別 |
|---|---|---|
| 1 | `execute(1)`：檢查停止 → case 1 | Rover |
| 2 | `explore()`：spendEnergy(6)，20 → 14 | Rover（private） |
| 3 | `addSamples(exploreYield())`：問實際物件要產量 | 呼叫者在 Rover |
| 4 | `exploreYield()` 回 2 | StandardRover（實際物件） |
| 5 | `countAction()`，回「成功」 | Rover |

換成 HeavyRover 只有第 4 步不同（回 3）。

### 回歸檢查（行為必須和第八週相同）

CompareMissions（和起始碼的輸出逐行比對，完全相同）：

```text
=== 一般探測車 ===
=== 任務回放 ===
步驟 1: 指令=1, 結果=成功, 能源=14
步驟 2: 指令=1, 結果=成功, 能源=8
步驟 3: 指令=2, 結果=成功, 能源=6
指令次數[0..3]=[0, 2, 1, 0]
步數=3, 成功=3, 拒絕=0, 略過=0
最低能源=6
最終能源=6, 樣本數=5, 行動次數=3 -> 任務成功
電量百分比=30.0
=== 重型探測車 ===
=== 任務回放 ===
步驟 1: 指令=1, 結果=成功, 能源=14
步驟 2: 指令=1, 結果=成功, 能源=8
指令次數[0..3]=[0, 2, 0, 0]
步數=2, 成功=2, 拒絕=0, 略過=1
最低能源=8
最終能源=8, 樣本數=6, 行動次數=2 -> 任務成功
電量百分比=40.0
```

MissionLog：

```text
=== 任務回放 ===
步驟 1: 指令=1, 結果=成功, 能源=14
步驟 2: 指令=1, 結果=成功, 能源=8
步驟 3: 指令=2, 結果=成功, 能源=6
指令次數[0..3]=[0, 2, 1, 0]
步數=3, 成功=3, 拒絕=0, 略過=0
最低能源=6
最終能源=6, 樣本數=5, 行動次數=3 -> 任務成功
電量百分比=30.0
```

HeavyRoverTry（15 行全部相符）：

```text
鑽探: 成功 （預期 成功） 相符
鑽探後: 12/3/1/1 （預期 12/3/1/1） 相符
探索: 成功 （預期 成功） 相符
探索後: 6/6/2/1 （預期 6/6/2/1） 相符
任務完成後鑽探: 任務已停止 （預期 任務已停止） 相符
完成後狀態維持: 6/6/2/1 （預期 6/6/2/1） 相符
能源不足: 能源不足 （預期 能源不足） 相符
能源不足時狀態維持: 7/0/0/0 （預期 7/0/0/0） 相符
能源剛好足夠: 成功 （預期 成功） 相符
能源剛好足夠時的狀態: 0/3/1/1 （預期 0/3/1/1） 相符
能源耗盡後無法充電: 任務已停止 （預期 任務已停止） 相符
初始能源為零: 任務已停止 （預期 任務已停止） 相符
耗盡後狀態維持: 0/0/0/0 （預期 0/0/0/0） 相符
初始已達標: 任務已停止 （預期 任務已停止） 相符
達標後狀態維持: 20/5/0/0 （預期 20/5/0/0） 相符
```

### B4 編譯實驗（兩個都做）

| 實驗 | 改一處 | 預測 | 實際第一個診斷 |
|---|---|---|---|
| 一 | CompareMissions 的 `new StandardRover(20, 0)` 改成 `new Rover(20, 0)` | 編譯錯誤，抽象類別不能 new | `Rover is abstract; cannot be instantiated` |
| 二 | 刪除 StandardRover 的產量覆寫 | 編譯錯誤，漏覆寫抽象方法 | `StandardRover is not abstract and does not override abstract method exploreYield() in Rover` |

原因：Rover 是抽象類別，不完整，所以不能直接建立；具體子類別必須補上所有抽象方法。

**Mission 為何仍可把欄位宣告為 Rover？** 抽象類別不能 new，但可以當變數和欄位的宣告型態。實際放進去的一定是具體子類別（StandardRover 或 HeavyRover），Mission 只需要 Rover 的整套行為，不必知道是哪種車，所以 Mission 一行都不用改。

## C｜共用樣本報表（TODO 3–4）

### 介面草案（寫程式前先寫）

| 草案問題 | 我的判斷 |
|---|---|
| 報表應從來源讀到什麼？方法需要參數嗎？ | 只要讀到「目前樣本數」一個整數，不需要參數 |
| 方法的回傳型態與簽名 | `int getSamples()`，回傳非負整數 |
| 哪兩種類別應提供此方法？讀取會改變什麼狀態？ | Rover（整個探測車家族）與 SampleTray；讀取不可以改變任何狀態 |

### 為什麼不讓 SampleTray extends Rover？

樣本盒不是一種探測車：它沒有能源、不會探索、不會停止。硬繼承的話，它會帶著 execute、spendEnergy 這些沒有意義的方法，甚至能交給 Mission 跑任務，錯了卻能編譯。兩者唯一的共同點是「能提供樣本數」，這是能力（can-do），所以用介面。

### TODO 3–4

```java
// 3a｜SampleSource.java
public interface SampleSource {
    int getSamples();
}

// 3b｜Rover.java
public abstract class Rover implements SampleSource {
    @Override
    public int getSamples() { return samples; }

// 3c｜SampleTray.java
public class SampleTray implements SampleSource {
    @Override
    public int getSamples() { return samples; }

// 4｜SampleReport.java
public static void print(String label, SampleSource source) {
    System.out.println(label + " 樣本數=" + source.getSamples());
}
```

順序錯的實驗：介面還是空的時候就先做 3b（在 Rover 的 getSamples 加 @Override），出現：

```text
Rover.java:25: error: method does not override or implement a method from a supertype
    @Override
    ^
1 error
```

所以要先完成 3a，再加 @Override。

預測：重型探測車 6（探索兩次 3 + 3）、樣本盒 4、空盒 0。實際（`java -cp out SampleReportDemo`）：

```text
重型探測車 樣本數=6
樣本盒 樣本數=4
空盒 樣本數=0
```

| 呼叫 | source 宣告型態 | 實際物件 | 執行的 getSamples() | 數量來源 |
|---|---|---|---|---|
| 重型探測車 | SampleSource | HeavyRover | Rover 的版本（繼承） | 探索兩次 3 + 3 |
| 樣本盒 | SampleSource | SampleTray | SampleTray 的版本 | 建構時 4 |
| 空盒 | SampleSource | SampleTray | SampleTray 的版本 | 建構時 0 |

HeavyRover 沒有寫 getSamples，但它繼承 Rover，而 Rover 實作了介面，所以 HeavyRover 也是 SampleSource。

**抓「寫死數字」的輸入**：在 experiments 副本把樣本盒改成 9 份。如果 SampleTray 寫死回傳 4，就會印 4；實際印 9，證明它回傳的是自己的欄位：

```text
重型探測車 樣本數=6
樣本盒 樣本數=9
空盒 樣本數=0
```

**讀取沒有副作用**：同一台重型車讀兩次，結果相同，狀態仍是 8/6/2：

```text
第一次讀 樣本數=6
第二次讀 樣本數=6
讀取後狀態=8/6/2
```

## D｜範例三：巢狀類別與匿名類別

預測：兩行都是 `測試資料重量=2`。

```text
測試資料重量=2
測試資料重量=2
```

- 兩個 `getWeight()`：一個在具名的 `private static class FixedWeight` 裡，一個在 `new Weighable() { ... }` 的大括號裡。
- 兩個物件都實作 Weighable，`show` 的參數型態就是 Weighable，所以能交給同一個 show。這和作業的 `SampleReport.print(String, SampleSource)` 是同一個設計。
- 編譯後在 out-examples 看到 `FixtureDemo$FixedWeight.class` 和 `FixtureDemo$1.class`，後者是編譯器替匿名類別取的名字。

## E｜AI 審查：報表的參數型態

### 補強後的 Prompt（送出前寫好）

```text
請幫我寫地面站的樣本報表方法 SampleReport.print(String label, SampleSource source)，同一個方法要同時處理探測車（Rover 家族，例如 HeavyRover）和樣本盒 SampleTray。
共用操作是介面 SampleSource 的 int getSamples()，回傳目前樣本數（非負），讀取不能改變任何狀態。
資料由各個來源自己保存；報表只讀一次 getSamples() 並印一行「標籤 樣本數=數量」，參數型態必須保留 SampleSource，不要改成 Rover 或 SampleTray。
驗收：HeavyRover(20,0) 跑 {1,1,2} 後印「重型探測車 樣本數=6」；SampleTray(4) 印「樣本盒 樣本數=4」；SampleTray(0) 印「空盒 樣本數=0」。
```

### 教師示範的模擬 AI 回覆

```java
public static void print(String label, Rover source) {
    System.out.println(label + " 樣本數=" + source.getSamples());
}
```

預測：輸出格式和讀取寫法可以用；但參數型態是 Rover，重型車能通過，兩個樣本盒傳不進去（SampleTray 不是 Rover）。

在 ai-check 副本（本人完成的 src 檔加上模擬 AI 的 SampleReport）編譯：

```text
SampleReportDemo.java:16: error: incompatible types: SampleTray cannot be converted to Rover
        SampleReport.print("樣本盒", tray);
                                  ^
SampleReportDemo.java:17: error: incompatible types: SampleTray cannot be converted to Rover
        SampleReport.print("空盒", empty);
                                 ^
Note: Some messages have been simplified; recompile with -Xdiags:verbose to get full output
2 errors
```

最小修正只改參數型態一個字：`Rover source` → `SampleSource source`。用同一組三個案例重測：

```text
重型探測車 樣本數=6
樣本盒 樣本數=4
空盒 樣本數=0
```

採納格式與讀取寫法，拒絕 Rover 參數型態。理由：報表只需要「讀樣本數」這一個能力，參數用介面，以後的新來源（例如課後作業的 SampleBatch）不改報表就能接上。

## F｜看圖核對責任

1. Mission 的欄位需要 **Rover**（`private Rover rover`），因為任務要用到整套探測車行為（execute、isStopped、getEnergy…）；SampleReport.print 的參數只需要 **SampleSource**，因為它只讀樣本數。
2. SampleTray 的箭頭接到 SampleSource 而不是 Rover：樣本盒不是探測車，它只是「能提供樣本數」，所以是實作介面（虛線＋空心三角），不是繼承。
3. 介面方法在實作類別漏寫 public，編譯器不接受：範例二實測出現「attempting to assign weaker access privileges; was public」。

## G｜保存及取回

- [x] 正式 src 重新編譯，CompareMissions 與 SampleReportDemo 符合預期
- [x] 排除 `out/`、`.class`、`experiments/`、`ai-check/`
- [x] commit `7653fb3`「第九週 抽象類別與介面」
- [x] 本人電腦執行 `verify_week09.ps1`（在暫存資料夾重新編譯 src 與 examples）：通過 21 項，失敗 0 項；SampleReportDemo 實際三行為「重型探測車 樣本數=6、樣本盒 樣本數=4、空盒 樣本數=0」

## 課後作業：SampleBatch 接上同一份報表

```java
public class SampleBatch implements SampleSource {
    private final int firstCount;
    private final int secondCount;

    public SampleBatch(int firstCount, int secondCount) {
        this.firstCount = firstCount;
        this.secondCount = secondCount;
    }

    @Override
    public int getSamples() {
        return firstCount + secondCount;
    }
}
```

SampleBatch 實作既有的 SampleSource，SampleReport 一個字都沒改，仍用同一個 `SampleReport.print`。

| 案例 | 兩批數量 | 預期 |
|---|---|---|
| 主要案例 | 13、29 | 混合樣本 樣本數=42 |
| 邊界 | 0、0 | 空批次 樣本數=0 |
| 邊界 | 100、100 | 滿載批次 樣本數=200 |
| 一致性 | 同一物件再讀一次 | 再次讀取 樣本數=42 |
| 原有來源不變 | 重型車、樣本盒 | 6、4 |

實際輸出（`java -cp out SampleBatchDemo`）：

```text
混合樣本 樣本數=42
空批次 樣本數=0
滿載批次 樣本數=200
再次讀取 樣本數=42
重型探測車 樣本數=6
樣本盒 樣本數=4
```

**能抓出漏算其中一批**：13、29、42 三個數字都不同。在副本故意寫錯來驗證：

- 漏算第一批（只回傳第二批）：「混合樣本」印 `混合樣本 樣本數=29`
- 漏算第二批（只回傳第一批）：「混合樣本」印 `混合樣本 樣本數=13`

兩種錯誤都和正確值 42 不同，所以這個案例抓得到。若有人寫死 42，換一組數字就會露出來。

**責任差別**：Rover 用抽象類別，是因為所有探測車共用狀態、建構子和探索流程，只有產量不同，抽象方法能強迫每種車交代產量。SampleBatch 不是探測車，沒有能源也不會探索，它和報表的關係只是「能提供樣本數」，所以實作介面就能接入，報表不必改。

## 選做：匿名類別提供固定樣本數

預測：兩行都是 3，一個來自具名的 SampleTray(3)，一個來自匿名類別。

```java
SampleSource fixed = new SampleSource() {
    @Override
    public int getSamples() {
        return 3;
    }
};
```

實際輸出（`java -cp out AnonymousSourceDemo`）：

```text
具名樣本盒 樣本數=3
匿名固定來源 樣本數=3
```

比較：具名的 SampleTray 可以在任何地方重複 new，數量由建構子決定；匿名類別沒有名字，只能在寫它的那一處使用，數字也寫死在裡面，適合只用一次的測試資料。
