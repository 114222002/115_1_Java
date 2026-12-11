# 第十週實驗報告：過載與多型（115_12_11）

姓名：陳俊彰　學號：A114222002
GitHub：https://github.com/114222002/115_1_Java/tree/main/115_12_11

## 環境

- JDK：家裡 Temurin 21；學校電腦 JDK 24＋IntelliJ IDEA。投影片的診斷訊息是 JDK 22，字句相同。
- `java-10/src`：starter 13 檔＋課後作業 QuickSampleDemo，共 14 檔。`java-10/examples`：MemberOverloadDemo，和 src 分開編譯（輸出到 out-examples）。
- 編譯實驗在 `experiments/` 副本做，AI 除錯在 `ai-check/` 副本做，一次只改一處，記錄後丟棄，不提交。
- 本資料夾中的 `HomeWork_Abstract`、`HomeWork_Interface` 是 12/11 課堂上依老師指示做的 IDEA 練習專案，不屬於本報告。

## A1｜兩車診斷（覆寫複習）

預測：兩個變數都宣告為 Rover，實際物件一台 StandardRover、一台 HeavyRover。探索耗 6 格，一般車每次 2 份、重型車 3 份。重型車探索兩次已有 6 份達標，不會讀到第 3 筆掃描；一般車兩次只有 4 份，會讀到掃描。

| | 一般車 | 重型車 |
|---|---|---|
| 第 1 次探索 | 14 格／2 份 | 14 格／3 份 |
| 第 2 次探索 | 8 格／4 份 | 8 格／6 份 → 達標 |
| 第 3 筆掃描 | 6 格／5 份 → 達標 | 沒讀到（略過=1） |
| 能源/樣本/行動 | 6/5/3 | 8/6/2 |

實際（`java -cp out CompareMissions`）和預測相同，也和第九週逐行相同：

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

同一個探索流程有兩種產量，是因為 `exploreYield()` 是覆寫：Rover 的 explore 呼叫它時，執行時看實際物件回 2 或 3。

## A2｜會員短例：先選簽名，再決定執行哪個版本

| 呼叫 | 引數個數與型態 | 編譯時選的簽名 | 執行時 | 印出 |
|---|---|---|---|---|
| `member.describe()` | 0 個 | member 宣告為 Member → Member 的 `describe()` | 實際物件是 VIP → 執行 VIP 的覆寫 | VIP 會員 |
| `vip.describe(30)` | 1 個 int | `describe(int)` | 只有一個版本 | VIP 會員 點數=30 |
| `vip.describe("迎新")` | 1 個 String | `describe(String)` | 只有一個版本 | VIP 會員 活動=迎新 |

```text
VIP 會員
VIP 會員 點數=30
VIP 會員 活動=迎新
```

簽名＝方法名稱＋參數型態列表；參數名稱和回傳型態不算。`describe()`、`describe(int)`、`describe(String)` 是三個不同的簽名。

## A3｜兩個編譯預測（experiments 副本）

| 改一處 | 預測 | 實際第一個診斷 |
|---|---|---|
| 在 `describe(int points)` 上加 `@Override` | 不能編譯：Member 沒有 `describe(int)`，這是過載不是覆寫 | `method does not override or implement a method from a supertype` |
| 再宣告 `public int describe(int points) { return points; }` | 不能編譯：只差回傳型態，簽名都是 `describe(int)` | `method describe(int) is already defined in class VipMember` |

### 覆寫 vs 過載

| | 覆寫（第 8 週） | 過載（本週） |
|---|---|---|
| 簽名 | 和父類別相同 | 同名、參數不同 |
| 何時決定 | 執行時，看實際物件 | 編譯時，看引數的宣告型態 |
| `@Override` | 建議加 | 不能加 |
| 本課例子 | `exploreYield()`、`describe()` | `describe(int)`、`SampleReport.print(...)` |

## A4｜同一台車、兩種參考

預測：`print(label, rover)` 兩個版本都放得進去，Rover 比 SampleSource 具體 → 詳報，有能源；`print(label, source)` 的 SampleSource 放不進 Rover 參數 → 只剩共用版，沒有能源。

| 呼叫 | 編譯時（宣告型態） | 執行時 | 輸出 |
|---|---|---|---|
| `print("重型探測車", rover)` | Rover：兩版都能用，選較具體的 `print(String, Rover)` | 讀同一台車 | 樣本數=6 能源=8 |
| `print("重型探測車", source)` | SampleSource：只有 `print(String, SampleSource)` 能用 | 讀同一台車 | 樣本數=6 |

兩個變數指向同一個物件，能源 8、樣本 6 只有一份。static 的 print 選好之後，不會因為物件「其實是 HeavyRover」在執行時重選。

## B｜新增簽名並檢查舊入口（TODO 1–3）

```java
// TODO 1｜車輛詳報
public static void print(String label, Rover rover) {
    System.out.println(label + " 樣本數=" + rover.getSamples() + " 能源=" + rover.getEnergy());
}

// TODO 3｜手動清點，共用版改成轉交
public static void print(String label, SampleSource source) {
    print(label, source.getSamples());
}
public static void print(String label, int samples) {
    System.out.println(label + " 樣本數=" + samples);
}
```

```java
// TODO 2｜SampleReportDemo
SampleSource source = heavy;
SampleReport.print("重型探測車", source);
SampleReport.print("樣本盒", tray);
SampleReport.print("空盒", empty);
```

### 舊入口 SampleReportDemo 的三個階段

| 階段 | 三行實際輸出 | 重型車呼叫選到的簽名及理由 |
|---|---|---|
| 新增簽名前（starter） | 樣本數=6／4／0 | `print(String, SampleSource)`：唯一放得進去的版本 |
| 只做 TODO 1、還沒改呼叫 | **樣本數=6 能源=8**／4／0 | `print(String, Rover)`：heavy 宣告為 Rover，較具體 |
| 改呼叫並完成 TODO 3 | 樣本數=6／4／0 | `print(String, SampleSource)`：引數宣告為 SampleSource；本體再轉交 int 版 |

只做 TODO 1 時的實際輸出（舊程式一個字都沒改，第一行卻變了）：

```text
重型探測車 樣本數=6 能源=8
樣本盒 樣本數=4
空盒 樣本數=0
```

兩個盒子全程不變：SampleTray 不是 Rover，從來放不進 Rover 參數。教訓：新增一個過載不只多一個選擇，也可能搶走已經存在的呼叫，所以加完要重跑舊入口。修正方法不是刪掉詳報版（同一台車需要兩種入口），而是在呼叫處用 SampleSource 參考傳入。

完成後的實際輸出（`java -cp out SampleReportDemo`）：

```text
重型探測車 樣本數=6
樣本盒 樣本數=4
空盒 樣本數=0
```

### 轉交到自己的陷阱（experiments 副本）

把 Rover 版的本體改成 `print(label, rover);`：rover 宣告為 Rover，編譯器選到的還是這個方法，一直呼叫自己：

```text
Exception in thread "main" java.lang.StackOverflowError
	at SampleReport.print(SampleReport.java:17)
	at SampleReport.print(SampleReport.java:17)
	at SampleReport.print(SampleReport.java:17)
```

轉交方向要往更簡單的參數走：SampleSource → int。我的共用版是 `print(label, source.getSamples())`，引數是 int，所以選到 int 版，不會繞回自己；輸出格式「樣本數=」只寫在 int 版一處。

## C｜並排六個呼叫（TODO 4）

```java
SampleSource source = rover;
SampleReport.print("重型探測車", rover);
SampleReport.print("重型探測車", source);
SampleReport.print("樣本盒", new SampleTray(4));
SampleReport.print("空盒", new SampleTray(0));
SampleReport.print("手動清點", 7);
SampleReport.print("手動清點", 0);
```

| 行 | 引數宣告型態 | 選到的 print | 預期 |
|---|---|---|---|
| 1 | Rover | `(String, Rover)` | 樣本數=6 能源=8 |
| 2 | SampleSource | `(String, SampleSource)` → 轉交 int 版 | 樣本數=6 |
| 3 | SampleTray | `(String, SampleSource)` → 轉交 int 版 | 樣本數=4 |
| 4 | SampleTray | `(String, SampleSource)` → 轉交 int 版 | 樣本數=0 |
| 5 | int | `(String, int)` | 樣本數=7 |
| 6 | int | `(String, int)` | 樣本數=0 |

實際（`java -cp out SampleOverloadDemo`），六行都和預期相同：

```text
重型探測車 樣本數=6 能源=8
重型探測車 樣本數=6
樣本盒 樣本數=4
空盒 樣本數=0
手動清點 樣本數=7
手動清點 樣本數=0
```

兩個 0 走不同的路：空盒經共用版再轉交 int 版，手動清點直接進 int 版。

### 抓錯案例

| 想抓的錯誤 | 做法 | 預期 | 實際 | 判斷 |
|---|---|---|---|---|
| 報表把樣本盒的數字寫死 | experiments 副本把 `new SampleTray(4)` 改成 `new SampleTray(9)` | 第 3 行變成 9 | `樣本盒 樣本數=9`，其他五行不變 | 報表讀的是物件真的資料，沒有寫死 |

提交前已恢復六行基準。

## D｜模擬 AI 除錯

### 送出前寫的規格與預測

同一台重型車用 Rover 參考呼叫時，印詳報「樣本數＋能源」；用 SampleSource 參考呼叫時，只印共用一行「樣本數」。樣本盒用共用格式；手動清點給整數，也只印數量。報表只讀取，不改車輛狀態。預測同一台車經兩種參考應是「樣本數=6 能源=8」和「樣本數=6」。

### 重現（ai-check 副本：本人完成的 src＋老師的 ai/SampleReport.java）

```java
public static void print(String label, SampleSource source) {
    if (source instanceof Rover) {
        print(label, (Rover) source);
        return;
    }
    print(label, source.getSamples());
}
```

可以編譯。SampleOverloadDemo 實際：

```text
重型探測車 樣本數=6 能源=8
重型探測車 樣本數=6 能源=8     ← 違反規格，應為「重型探測車 樣本數=6」
樣本盒 樣本數=4
空盒 樣本數=0
手動清點 樣本數=7
手動清點 樣本數=0
```

只有第二行錯，盒子和手動四行都對，只測那四行會漏抓。舊入口 SampleReportDemo 也被抓到同一個錯：第一行變成 `重型探測車 樣本數=6 能源=8`。

**D3：** 呼叫端 `print("重型探測車", source)` 的 source 宣告為 SampleSource，編譯時選的是共用版 `print(String, SampleSource)`；但方法本體用 `instanceof` 發現實際物件是 Rover，轉型後又轉交給 `print(String, Rover)`，所以多印了能源。呼叫端特意選的共用格式被方法本體蓋掉。

### 最小修正與重測

只刪掉造成違規的轉交：整個 `if`（含 `return`），保留用數量轉交那一行。

```java
public static void print(String label, SampleSource source) {
    print(label, source.getSamples());
}
```

同一入口重跑，六行回到 C 段：

```text
重型探測車 樣本數=6 能源=8
重型探測車 樣本數=6
樣本盒 樣本數=4
空盒 樣本數=0
手動清點 樣本數=7
手動清點 樣本數=0
```

舊入口 SampleReportDemo 也恢復成 6／4／0。

**D5 討論：** AI 的寫法在 Java 語法上沒錯，`instanceof`＋轉型能編譯、能執行，「依實際物件決定行為」本身也合理。錯在不符合本週規格：規格讓呼叫端用參考型態選格式，AI 版讓呼叫端就算刻意傳 SampleSource 也拿不到共用一行。如果需求改成「只要是車就一律印能源」，AI 的輸出就對了；但更好的做法是讓 Rover 覆寫一個提供報表內容的方法（像 HeavyRover 覆寫 `exploreYield()`），報表就不必認得 Rover，也不用轉型，以後新增有詳報的來源也不用回頭改 SampleReport。

## E｜同儕說明重點

- 同一台車為什麼有兩種報表？→ 呼叫處引數的宣告型態不同，編譯時就選了不同的 print（SampleOverloadDemo 第 14、15 行）。
- 相同探索流程為什麼有兩種產量？→ `exploreYield()` 覆寫，執行時看實際物件（Rover 第 78 行 `addSamples(exploreYield())`，HeavyRover 第 25 行回 3）。

## G｜保存及取回

- [x] 正式 src 重跑舊入口 SampleReportDemo（3 行）、新入口 SampleOverloadDemo（6 行）、CompareMissions（6/5/3、8/6/2）
- [x] 排除 `out/`、`.class`、`experiments/`、`ai-check/`
- [x] commit／push：「第十週 過載與多型」
- [x] 學校電腦（JDK 24）執行 `verify_week10.ps1`（在暫存資料夾重新編譯 src 與 examples）：通過 16 項，失敗 0 項；SampleOverloadDemo 六行、SampleReportDemo 三行、QuickSampleDemo 兩行、A3 兩個編譯錯誤、StackOverflowError、模擬 AI 原文與最小修正後的輸出都和預期相同

## 課後作業：樣本快速查詢

在課堂完成版的 SampleReport 新增單參數版本，只做一件事：補上固定標籤「快速查詢」，交給既有共用報表。

```java
public static void print(SampleSource source) {
    print("快速查詢", source);
}
```

入口 QuickSampleDemo：重型車 20/0 跑 `{1, 1, 2}`（宣告為 Rover），以及一個 0 份的樣本盒。

| 呼叫 | 引數個數 | 選到的 print | 預期 | 實際 |
|---|---|---|---|---|
| `SampleReport.print(rover)` | 1 | `print(SampleSource)` → 轉交 `print(String, SampleSource)` → int 版 | 快速查詢 樣本數=6 | 快速查詢 樣本數=6 |
| `SampleReport.print(new SampleTray(0))` | 1 | 同上 | 快速查詢 樣本數=0 | 快速查詢 樣本數=0 |

```text
快速查詢 樣本數=6
快速查詢 樣本數=0
```

**以 Rover 參考呼叫單參數版本時，為何只顯示樣本數？** 呼叫處只有一個引數，四個 print 裡只有 `print(SampleSource)` 的參數個數是 1，所以選它（rover 是 SampleSource，放得進去）。進到方法本體後，參數 source 的宣告型態是 SampleSource，再用兩個引數轉交時，`print(String, Rover)` 放不進去，只能選共用版 `print(String, SampleSource)`，所以不會印能源。呼叫行是 QuickSampleDemo 第 12 行，方法本體是 SampleReport 第 28 行 `print("快速查詢", source);`。

### 原入口回歸

加了單參數版之後重跑：SampleReportDemo 仍是 6／4／0 三行，SampleOverloadDemo 六行不變，CompareMissions 仍是 6/5/3、8/6/2，HeavyRoverTry 15 行相符。單參數版只有一個參數，不會搶走任何兩個引數的呼叫。

### 選做：過載呼叫 vs 不同方法名稱

```java
SampleReport.print("重型探測車", rover);          // 過載：要看 rover 的宣告型態才知道是詳報
SampleReport.printVehicle("重型探測車", rover);   // 不同名稱：在呼叫處一眼就看得出是車輛詳報
```

不同名稱在呼叫處比較容易看出是車輛詳報，也不會發生 TODO 2「新增方法後舊呼叫被搶走」的情況；過載的好處是使用者只要記一個名字 print。
