# 第八週實驗報告：覆寫與多型基礎（115_11_27）

姓名：陳俊彰　學號：A114222002
GitHub：https://github.com/114222002/115_1_Java/tree/main/115_11_27

## 環境

- JDK：Temurin 21.0.13.1（`java -version`、`javac -version` 都是 21），VS Code 與 IntelliJ IDEA 開同一個 `java-08`。
- `src` 共 11 檔：examples 三檔加 starter 八檔。`ai-check`、`experiments`、`transfer` 各自分開編譯，不和 src 的同名類別混在一起。
- 五個 main 入口：MemberDemo、MissionLog、HeavyRoverTry、CompareMissions、DrillMissionTry。
- 會編譯失敗的實驗都在暫存副本做，記錄後就丟掉，正式 src 不動。投影片上的錯誤訊息是用 JDK 22 跑的，我用 JDK 21 跑，字句相同。
- 本資料夾中另外的 `AI_Check_Inheritance`、`OverrindeExample`、`homework` 是課堂上依老師指示放的 IDEA 練習專案，不屬於本報告。

## A｜前週診斷（不跑程式先回答）

| 題 | 我的回答 |
|---|---|
| A1 第七週 HeavyRover 呼叫 `execute(1)` 得幾份？drill 為什麼沒改變它？ | 2 份。`execute(1)` 走的是 Rover 的 private explore，產量 2 寫死在裡面；drill 是另一個入口，沒有碰到探索流程 |
| A2 Rover、Mission、MissionStep 各負責什麼？ | Rover 保存目前狀態並執行行動規則；Mission 負責讀腳本、停止與返回流程、記錄歷史；MissionStep 是一步行動後的只讀快照。「目前狀態」會一直變，「歷史快照」建立後不變 |
| A3 子類別能直接讀寫 Rover 的 private samples 嗎？protected 是「只有子類別能用」嗎？ | 不能，要透過 protected 的 addSamples 等方法。protected 不只子類別能用，同一套件的其他類別也能用 |
| A4 版本與入口 | JDK 21；入口：MemberDemo、MissionLog、HeavyRoverTry、CompareMissions、DrillMissionTry |

## B｜會員範例：覆寫

### B1 先預測再執行

我的預測：
- 建構訊息三行：`Member 建構子: Amy`、`Member 建構子: Bob`、`VipMember 建構子: Bob`（建 Bob 時先跑父類別建構子）。
- Amy：120 ÷ 10 = 12 點；Bob：80 ÷ 10 = 8，領獎勵 +20 = 28 點。
- 三次 describe：Amy 用 Member 版；bob 和 memberView 都是 VIP 版，兩行一模一樣。

實際輸出（`java -cp out MemberDemo`）：

```text
Member 建構子: Amy
Member 建構子: Bob
VipMember 建構子: Bob
會員 Amy / 點數=12
VIP 會員 Bob / 點數=28 / 獎勵次數=1
VIP 會員 Bob / 點數=28 / 獎勵次數=1
```

預測全部正確。`memberView = bob` 只是多一個參考指向同一個 VipMember 物件，不會再跑建構子，也不會多一份點數。

### B2 `@Override` 在檢查什麼

在副本把 VIP 的方法改名成 `describeVIP`，保留 `@Override`：

```text
VipMember.java:19: error: method does not override or implement a method from a supertype
    @Override
    ^
1 error
```

再拿掉 `@Override`：可以編譯，但 `describeVIP` 只是新方法，三次 describe 都變成父類別版本：

```text
Member 建構子: Amy
Member 建構子: Bob
VipMember 建構子: Bob
會員 Amy / 點數=12
會員 Bob / 點數=28
會員 Bob / 點數=28
```

結論：`@Override` 本身不會產生多型，它讓「簽名打錯」從執行時的怪結果，變成編譯時就報錯。驗證完已還原。

### B3 `super.describe()`

在 `experiments/B3/VipMember.java` 改成 `return super.describe() + " / VIP";`。

預測三行說明：`會員 Amy / 點數=12`、`會員 Bob / 點數=28 / VIP`、`會員 Bob / 點數=28 / VIP`。

實際輸出：

```text
Member 建構子: Amy
Member 建構子: Bob
VipMember 建構子: Bob
會員 Amy / 點數=12
會員 Bob / 點數=28 / VIP
會員 Bob / 點數=28 / VIP
```

`super.describe()` 沒有建立另一個 Member 物件，它是在同一個 VipMember 物件上，指定執行父類別版本的方法。讀到的 name、points 就是這個物件裡由 Member 宣告的那一份。

## C｜宣告型態與實際物件

### C1

| 變數 | 宣告型態 | 實際物件 | 能呼叫 describe？ | 執行哪個 |
|---|---|---|---|---|
| bob | VipMember | VipMember | 能 | VIP 版 |
| memberView | Member | VipMember | 能 | VIP 版 |

### C2 三個單獨實驗（每次只改一處，先判斷再編譯，記錄後還原）

| 實驗 | 我的判斷 | 實際結果 |
|---|---|---|
| 加一行 `memberView.claimBonus();` | 編譯錯誤，Member 沒有宣告 claimBonus | 編譯錯誤 cannot find symbol（如下） |
| `memberView.describe();` | 能編譯，執行 VIP 版 | 能編譯，印出 VIP 版（見 B1 第 6 行） |
| VIP 改成 `describe(int amount)`，保留 `@Override` | 編譯錯誤，參數不同就不是覆寫 | 編譯錯誤（如下） |

```text
MemberDemo.java:19: error: cannot find symbol
        memberView.claimBonus();
                  ^
  symbol:   method claimBonus()
  location: variable memberView of type Member
1 error
```

```text
VipMember.java:19: error: method does not override or implement a method from a supertype
    @Override
    ^
1 error
```

### C3 兩個時間點

- 編譯時：看**宣告型態**有沒有這個方法 → memberView 是 Member，所以不能呼叫 claimBonus。
- 執行時：看**實際物件** → memberView 指向的是 VipMember，所以 describe 執行 VIP 版。
- 這條規則只適用可覆寫的實例方法；欄位、static 方法、private 方法不會依實際物件選版本。

## D｜探測車：讓重型車探索得 3 份

### 起始狀態（starter 原樣編譯）

- MissionLog：6/5/3 任務成功（一般車正確）。
- HeavyRoverTry：15 行中 2 行不符（探索後 6/5/2/1，預期 6/6/2/1）。
- DrillMissionTry：14 行中 4 行不符（指令 4 回無效指令）。
- CompareMissions：印「尚未完成：請建立兩個獨立任務」。

能編譯不等於已完成。

### D1 追蹤一次探索

| 步驟 | 執行的程式 | 在哪個類別 |
|---|---|---|
| 1 | `execute(1)`：未停止 → case 1 | Rover |
| 2 | `explore()`：扣 6 格 | Rover（private） |
| 3 | `exploreYield()` | 依實際物件：HeavyRover 回 3 |
| 4 | `addSamples(3)`、`countAction()` | Rover |

只有第 3 步會因車種不同而不同。D1-1 想法：如果只在 HeavyRover 加同名的 private explore，第 2 步**不會**走到它，因為 private 方法不能覆寫，Rover.execute 呼叫的永遠是 Rover 自己的 explore（E 段驗證）。

### D2–D3 TODO 1、TODO 2

```java
// TODO 1｜Rover.java 的 private explore()
if (!spendEnergy(6)) { return "能源不足"; }
addSamples(exploreYield());   // 原本是 addSamples(2)
countAction();
return "成功";

// TODO 2｜HeavyRover.java
@Override
protected int exploreYield() {
    return 3;
}
```

- 只改 TODO 1 時，MissionLog 仍是 6/5/3 任務成功；HeavyRoverTry 仍有兩行不符，因為 HeavyRover 還沒覆寫，繼承到的是 Rover 版本（回 2）。
- 只做 TODO 2、不做 TODO 1，結果一樣不符：父流程根本沒呼叫產量方法，子類別覆寫了也沒人用。
- 覆寫方法只回傳數字，不扣能源、不加樣本、不計次；計次仍由父類別 explore 做一次。

D3 預測（`HeavyRover h = new HeavyRover(20, 0)`）：

| 呼叫 | 回傳 | energy | samples | actionCount | drillCount |
|---|---|---|---|---|---|
| `h.drill()` | 成功 | 12 | 3 | 1 | 1 |
| `h.execute(1)` | 成功 | 6 | 6 | 2 | 1 |
| `h.drill()` | 任務已停止 | 6 | 6 | 2 | 1 |

實際輸出（`java -cp out HeavyRoverTry`，15 行全部相符）：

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

MissionLog（一般車回歸檢查，和第七週相同）：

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

### D4–D5 TODO 3：兩車比較

```java
Rover normal = new Rover(20, 0);
Mission normalMission = new Mission(normal);
normalMission.run(script);
show("一般探測車", normal, normalMission, script.length);

Rover heavy = new HeavyRover(20, 0);
Mission heavyMission = new Mission(heavy);
heavyMission.run(script);
show("重型探測車", heavy, heavyMission, script.length);
```

兩個參考都宣告成 Rover，各自有新車、新 Mission，沒有用 if 判斷車種，也沒有改 Mission。

實際輸出（`java -cp out CompareMissions`）：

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

重型車第二次探索後已有 6 份，Mission 下一輪先檢查停止，所以沒讀掃描（略過 1）。指令次數、最低能源、電量也因此和一般車不同。

### D5 邊界案例與本人反例

測試入口：`experiments/D5/EdgeCaseTry.java`（每個案例都用新車、新任務，用 Rover 參考交給 Mission）。

| 案例 | 預測：一般車 | 預測：重型車 |
|---|---|---|
| 6/2，`{1,3}` | 探索成功，0/4/1，能源耗盡，第 2 筆不讀 | 探索成功，0/5/1，任務成功（同時耗盡，以成功為準） |
| 5/0，`{1}` | 能源不足，5/0/0，任務未完成 | 同左，產量不影響拒絕 |
| 本人反例 20/0，`{1,2,2}` | 10/4/3，任務未完成 | 10/5/3，任務成功，3 步 |

實際輸出：

```text
邊界1 一般車 6/2 {1,3} -> 回傳[成功] 狀態 0/4/1 能源耗盡，已讀 1 步
邊界1 重型車 6/2 {1,3} -> 回傳[成功] 狀態 0/5/1 任務成功，已讀 1 步
邊界2 一般車 5/0 {1} -> 回傳[能源不足] 狀態 5/0/0 任務未完成，已讀 1 步
邊界2 重型車 5/0 {1} -> 回傳[能源不足] 狀態 5/0/0 任務未完成，已讀 1 步
反例 一般車 20/0 {1,2,2} -> 回傳[成功,成功,成功] 狀態 10/4/3 任務未完成，已讀 3 步
反例 重型車 20/0 {1,2,2} -> 回傳[成功,成功,成功] 狀態 10/5/3 任務成功，已讀 3 步
```

**本人反例能抓到什麼錯**：這個案例裡重型車要到第 3 步才剛好 5 份，數字卡得很緊。
- 如果 TODO 1 漏做（父流程仍寫死 2），重型車會變成 10/4/3 任務未完成。
- 如果覆寫的產量方法裡多寫了 `countAction()`，行動次數會變成 4。

在副本實際做出這兩種錯誤來驗證：

```text
TODO 1 漏做：
反例 重型車 20/0 {1,2,2} -> 回傳[成功,成功,成功] 狀態 10/4/3 任務未完成，已讀 3 步

產量方法多計一次行動：
反例 重型車 20/0 {1,2,2} -> 回傳[成功,成功,成功] 狀態 10/5/4 任務成功，已讀 3 步
```

兩種錯都會被這個反例抓到；預設 `{1,1,2}` 只看「任務成功」的話，抓不到第一種錯（5 份和 6 份都算成功）。

### D6 TODO 4：任務腳本下指令 4

```java
@Override
public String execute(int command) {
    if (command == 4) { return drill(); }
    return super.execute(command);
}
```

預測（腳本 `{4, 1}`）：

| 項目 | 一般車 Rover(20,0) | 重型車 HeavyRover(20,0) |
|---|---|---|
| 第 1 步（指令 4） | 無效指令 | 成功（鑽探） |
| 最終 energy/samples/actionCount | 14/2/1 | 6/6/2，鑽探 1 次 |
| outcome、已讀步數 | 任務未完成，2 步 | 任務成功，2 步 |

實際輸出（`java -cp out DrillMissionTry`，14 行全部相符）：

```text
重型車：指令4的結果: 成功 （預期 成功） 相符
重型車：任務後狀態: 6/6/2/1 （預期 6/6/2/1） 相符
重型車：任務結果與已讀步數: 任務成功/2 （預期 任務成功/2） 相符
重型車：指令次數[0..3]: [0, 1, 0, 0] （預期 [0, 1, 0, 0]） 相符
一般車：指令4的結果: 無效指令 （預期 無效指令） 相符
一般車：任務後狀態: 14/2/1 （預期 14/2/1） 相符
一般車：成功／拒絕筆數: 1/1 （預期 1/1） 相符
能源不足時下指令4: 能源不足 （預期 能源不足） 相符
能源不足時狀態維持: 7/0/0/0 （預期 7/0/0/0） 相符
已達標後下指令4: 任務已停止 （預期 任務已停止） 相符
已達標後狀態維持: 20/5/0/0 （預期 20/5/0/0） 相符
重型車掃描仍用原規則: 成功 （預期 成功） 相符
掃描後狀態: 18/1/1/0 （預期 18/1/1/0） 相符
重型車的無效指令: 無效指令 （預期 無效指令） 相符
```

- Mission 一行都沒改：它呼叫 `rover.execute(4)`，宣告型態是 Rover 所以能編譯；執行時實際物件是 HeavyRover，就跑到覆寫的 execute，再進入 drill。
- 如果改成在 Mission.run 裡判斷「是不是重型車」，以後每加一種有特殊指令的車，都要回頭改 Mission（還要轉型）。用覆寫的話只要改新車自己。
- `countCommands` 仍只統計 0～3，所以重型車的指令次數是 `[0, 1, 0, 0]`，指令 4 只記在日誌和成功筆數裡。

## E｜AI Code Review：模擬 AI 的 private explore

來源：教師設計的模擬 AI 回覆，**不是真實 AI 對話**。需求是「保留 Rover 的探索流程，讓 HeavyRover 每次探索得 3 份，成本與停止規則不變」。模擬 AI 宣稱「在子類別加同名 private explore，execute 就會自動使用它」。

### E1 先預測（不跑程式）

- 能編譯：子類別可以有自己的 private 方法，不會衝突。
- 鑽探後再 `execute(1)`，samples 是 3 + 2 = **5**，不是 6。
- `execute` 寫在 Rover 裡，呼叫的是 **Rover 自己的** private explore；private 方法不能被覆寫，子類別那個同名方法根本不會被呼叫。

預測和 D 段完成碼先以 commit 保存，接著才把模擬 AI 原文放進 ai-check（commit `[AI] 模擬AI原文`）。

### E2 在 ai-check 重現

`ai-check` 只放三檔：本人完成的 Rover.java、HeavyRoverTry.java、模擬 AI 的 HeavyRover.java。

```text
鑽探: 成功 （預期 成功） 相符
鑽探後: 12/3/1/1 （預期 12/3/1/1） 相符
探索: 成功 （預期 成功） 相符
探索後: 6/5/2/1 （預期 6/6/2/1） 不符
任務完成後鑽探: 任務已停止 （預期 任務已停止） 相符
完成後狀態維持: 6/5/2/1 （預期 6/6/2/1） 不符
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

能編譯，drill 也正確，只有兩行不符。5 份和 6 份都算達標，所以只看「任務成功」抓不到這個錯，一定要看精確的 samples。

### E3 證明它不是覆寫

在副本裡 AI 的 explore 前加 `@Override`，只編譯：

```text
HeavyRover.java:17: error: method does not override or implement a method from a supertype
    @Override
    ^
1 error
```

編譯器明確說它沒有覆寫任何父類別方法。記錄後已還原。

文字判讀：把父類別的產量方法改成 static 行不行？不行。static 方法不能被實例方法覆寫，也不會依實際物件選版本。我在副本實測過：

```text
HeavyRover.java:26: error: exploreYield() in HeavyRover cannot override exploreYield() in Rover
    protected int exploreYield() {
                  ^
  overridden method is static
HeavyRover.java:25: error: method does not override or implement a method from a supertype
    @Override
    ^
2 errors
```

### E4 最小修正與同入口重測

修正只做兩件事：刪除子類別的 private explore，改成覆寫 `exploreYield()`。不為產量重寫 execute、不改 drill、不改父類別。

```diff
-    // 模擬AI提出的探索方法，請核對是否符合父類別契約。
-    private String explore() {
-        if (!spendEnergy(6)) { return "能源不足"; }
-        addSamples(3);
-        countAction();
-        return "成功";
-    }
+    @Override
+    protected int exploreYield() {
+        return 3;
+    }
```

重新編譯，跑同一個 HeavyRoverTry，15 行全部相符：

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

保存順序：D 段完成 → `[AI]` 原文 → `[fix]` 修正（commit 碼見 G 節）。修正是自己改的最小差異，沒有拿老師答案整份蓋過去。

### E5 補強 Prompt

```text
請只在 HeavyRover 新增覆寫方法 @Override protected int exploreYield()，固定回傳 3，名稱、無參數與回傳型態 int 都必須和 Rover 相同。
這個方法只能回傳數字，不可以扣能源、加樣本或呼叫 countAction()，也不要新增 private explore 或重寫 execute 的探索流程。
Rover 的 private explore 會呼叫 exploreYield()，請不要修改 Rover 與 Mission。
預期：HeavyRover(20,0) 跑 {1,1,2} 應得 8/6/2、任務成功、已讀 2 步；HeavyRover(6,2) 跑 {1,3} 應得 0/5/1、任務成功、已讀 1 步。
請說明哪些是推論，不要宣稱已實際執行。
```

## F｜UML 與課末檢核

### F1

在 `diagrams/dispatch_practice.puml` 補上 Rover 的 `# exploreYield() : int`（保留 `- explore()`），HeavyRover 的 `# exploreYield() : int` 和 `+ execute(command : int) : String`，用 note 標示覆寫。繼承箭頭指向 Rover；Mission 的欄位仍是 Rover，沒有新增 Mission → HeavyRover。改完後在本人電腦重新產生 SVG 並打開核對，圖和說明見 `java-08/DESIGN.md`。

### F2

1. **用 Rover 參考指向 HeavyRover，會把它變成一般車嗎？** 不會。參考的型態只決定能呼叫哪些方法，物件本身仍是 HeavyRover，探索仍得 3 份。
2. **宣告型態不同的兩個參考能指向同一個物件嗎？** 可以，例如 `VipMember bob` 和 `Member memberView = bob` 指向同一個 VIP 物件。
3. **為什麼 private explore 可以保留，重型車仍能改產量？** 因為 explore 裡會呼叫可覆寫的 exploreYield()，執行時依實際物件選到 HeavyRover 的版本。
4. **產量覆寫方法為什麼不該 countAction()？** 計次已經由父類別 explore 做一次，再加一次行動次數就會多 1（D5 反例實測變成 4）。
5. **D6 不用 super、整份抄 switch 進子類別會怎樣？** 父類別的規則一改，子類別那份就要跟著改，容易修一漏一，兩種車行為變得不一致。

### F3

課後遷移選路線 A：SurveyRover，產量 1（見下節與 DESIGN.md）。

## 課後作業：路線 A SurveyRover（精細採樣車）

```java
public class SurveyRover extends Rover {
    public SurveyRover(int energy, int samples) {
        super(energy, samples);
    }

    @Override
    protected int exploreYield() {
        return 1;
    }
}
```

只覆寫產量方法，沒有重複宣告父類別的狀態，也沒有重寫 execute。測試入口 `transfer/SurveyRoverTry.java` 用 Rover 參考接收，交給同一份 Mission，沒有用 if 判斷車種。

預測：

| 案例 | 預測 |
|---|---|
| 20/0，`{1,1,2}` | 6/3/3，任務未完成，3 步 |
| 6/4，`{1,3}` | 0/5/1，任務成功，1 步 |
| 5/0，`execute(1)` | 能源不足，5/0/0 |
| 20/5，`execute(1)` | 任務已停止，20/5/0 |
| 本人反例 20/3，`{1,1}` | 8/5/2，任務成功，2 步 |
| 比較：一般車 20/0，`{1,1,2}` | 6/5/3，任務成功，3 步 |
| 比較：一般車 20/3，`{1,1}` | 14/5/1，任務成功，1 步 |

實際輸出：

```text
20/0 {1,1,2}: 6/3/3/任務未完成/3 （預期 6/3/3/任務未完成/3） 相符
6/4 {1,3}: 0/5/1/任務成功/1 （預期 0/5/1/任務成功/1） 相符
5/0 execute(1): 能源不足/5/0/0 （預期 能源不足/5/0/0） 相符
20/5 execute(1): 任務已停止/20/5/0 （預期 任務已停止/20/5/0） 相符
反例 20/3 {1,1}: 8/5/2/任務成功/2 （預期 8/5/2/任務成功/2） 相符
比較 一般車 20/0 {1,1,2}: 6/5/3/任務成功/3 （預期 6/5/3/任務成功/3） 相符
比較 一般車 20/3 {1,1}: 14/5/1/任務成功/1 （預期 14/5/1/任務成功/1） 相符
```

**本人反例能抓到什麼錯**：20/3 跑 `{1,1}` 時，採樣車要到第 2 步才剛好 5 份。如果產量方法沒有真正覆寫成功（例如名稱打錯又沒加 @Override），就會用到預設的 2，第 1 步就達標停止，結果變成 14/5/1、1 步，會顯示不符。

產量較少不代表比較差：精細採樣車三步內無法完成任務，是規格本身的效果。

## G｜保存及取回

- [x] 正式 src 重新編譯，MemberDemo、MissionLog、HeavyRoverTry（15 相符）、CompareMissions、DrillMissionTry（14 相符）都符合規格
- [x] ai-check 單獨編譯並重測（15 相符）
- [x] README 寫入口、JDK、完成度；puml 與 SVG 同步
- [x] 排除 `out/`、`.class`、IDE 暫存檔
- [x] commit 1 `41a24bb`「第八週 TODO1-4完成」
- [x] commit 2 `1d21bb9`「[AI] 模擬AI原文」：ai-check 放入模擬 AI 的 private explore 原稿
- [x] commit 3 `564f15a`「[fix] 刪除private explore改覆寫exploreYield」
- [x] commit 4 `dd415de`「第八週 報告UML與課後作業」；之後補交 dispatch_practice.svg 與本節紀錄
- [x] 本人電腦執行 `verify_week08.ps1`（在暫存資料夾重新編譯 src、ai-check、experiments、transfer）：通過 18 項，失敗 0 項，CompareMissions 兩段報表與預期一致
