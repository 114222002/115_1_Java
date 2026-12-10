# 第六週實驗報告：用類別圖分配責任（115_11_13）

姓名：陳俊彰　學號：A114222002
GitHub：https://github.com/114222002/115_1_Java/tree/main/115_11_13

## 環境

- JDK：Temurin 21.0.13.1（`D:\jdk\jdk-21.0.13.1+2`），編輯器 VS Code／IntelliJ IDEA。
- 在 `java-06` 執行：`javac -encoding UTF-8 -d out src/*.java`，再 `java -cp out MissionLog`。
- `src` 共 11 檔：starter 五檔加 examples 六檔。我沒有取得 examples 的老師原始檔，依投影片規格重寫，輸出和投影片逐行一致（見 C1、E3）。
- 驗證方式：`verify_week06.ps1` 在暫存資料夾複製 src、換腳本或改出錯誤副本後編譯執行。正式 src 不動，main 維持 `{1, 1, 2}`。

## A｜先備診斷

| 題 | 我的回答 |
|---|---|
| A1 MissionStep 保存目前狀態，還是已發生的某一步？ | 已發生的某一步：指令、行動後的能源、結果的歷史快照，建立後不能改 |
| A2 energy、samples、actionCount 原本在哪裡？ | 第五週在 `MissionLog.runMission` 裡，是區域變數；第六週搬進 Rover 的欄位 |
| A3 `history.add(step)` 會複製整個物件嗎？ | 不會，只複製參考值；清單裡存的是指向同一個 MissionStep 物件的參考 |
| A4 `{1,1,2}` 的最終能源／樣本／成功行動數與結果 | 6／5／3，任務成功 |

## B｜讀圖與第一張圖

### B1 只看 MissionStep 圖，判斷能不能呼叫

| 呼叫 | 能否編譯 | 理由 |
|---|---|---|
| `first.getEnergy();` | 能 | `+` public 實例方法，用物件呼叫 |
| `first.energy = 99;` | 不能 | `-` private 欄位，類別外看不到 |
| `MissionStep.getEnergy();` | 不能 | 沒有底線，不是 static，要用物件呼叫 |
| `new MissionStep();` | 不能 | 圖上只有三個參數的建構子，沒有無參數建構子 |

以上是依圖推論，沒有逐行編譯錯誤副本。Battery 範例的四題（`shared.getEnergy()`、`shared.energy = 99`、`Battery.getEnergy()`、`new Battery()`）規則相同，答案依序也是 能／不能／不能／不能。

### B2–B3 補兩個方法並產生 SVG

- 補上 `+ getEnergy() : int`、`+ isSuccessful() : boolean`，原本的欄位、建構子和「部分成員圖」note 都保留。
- 產圖方式：本人電腦執行 `java -jar D:\tools\plantuml.jar -charset UTF-8 -tsvg diagrams\*.puml`（由 `verify_week06.ps1` 呼叫）。
- 檢查結果：打開 `diagrams/practice.svg`，兩個方法都有 `+` 與回傳型態，沒有 static 底線。改了 `.puml` 之後都有重新產生 SVG，不拿舊檔當成果。
- 圖見 `java-06/DESIGN.md` 第 1 節。

## C｜關聯、相依與多重性

### C1 共享電池：先預測再執行

| 輸出 | 預測 | 理由 |
|---|---|---|
| A 用 6 格 | true | shared 有 8 格，剩 2 |
| B 用 6 格 | false | B 和 A 用同一顆電池，只剩 2 |
| C 用 6 格 | true | C 有自己的 8 格電池 |
| shared 剩幾格 | 2 | |
| 充電是否成功 | true | 2 + 5 = 7 |
| B 再用 6 格 | true | 7 − 6 |
| shared 剩幾格 | 1 | |

實際輸出（`java -cp out RelationDemo`）：

```text
燈具 A=true
燈具 B=false
燈具 C=true
共用電池能源=2
充電=true
燈具 B 再開啟=true
共用電池能源=1
```

預測全部正確。B 第一次失敗不是燈壞了，而是它欄位指向的那顆電池已經被 A 用掉。

### C2 用程式證據決定畫哪一種線

| 從 → 到 | 關係 | 證據 |
|---|---|---|
| Lamp → Battery | 關聯（實線 `-->`） | 欄位 `private Battery battery;` |
| Charger → Battery | 相依（虛線 `..>`） | 方法參數 `refill(Battery battery)` |
| RelationDemo → Lamp | 相依（虛線 `..>`） | main 的區域變數 a、b、c |

### C3 多重性

`Lamp "0..*" --> "1" Battery`：一支燈連到 1 顆電池；一顆電池可以被 0 到多支燈使用。這次 shared 剛好連到 2 支燈，但圖不能寫死 2。「1」要靠建構時傳入非 null 電池來維持，Java 不會自動檢查。

## D｜責任分配與 Mission

### D1 Rover 先預測再執行

| 操作 | 預測 |
|---|---|
| 初始 20/0，探索一次 | 成功/14/2/1 |
| 初始 0/0，直接充電 | 任務已停止/0（能源 0 已耗盡） |
| 初始 20/5，直接探索 | 任務已停止/20（已達 5 份樣本） |

實際輸出（`java -cp out RoverDemo`）：

```text
成功/14/2/1
任務已停止/0
任務已停止/20
```

四類別責任表見 `java-06/DESIGN.md` 第 2 節。重點：誰知道目前能源與樣本（Rover），誰就守住「成功或耗盡後不再行動」；誰知道腳本、歷史與已返回（Mission），誰就守住「不再讀、不再記」。

### D2 Mission 的三組 TODO

```java
// TODO 1 run
for (int command : script) {
    if (rover.isStopped()) {
        break;
    }
    String result = rover.execute(command);
    history.add(new MissionStep(command, rover.getEnergy(), result));
    if (command == 0) {
        returned = true;
        break;
    }
}

// TODO 2 countOk
int ok = 0;
for (MissionStep step : history) {
    if (step.isSuccessful()) { ok++; }
}
return ok;

// TODO 3 lowestEnergy
if (history.isEmpty()) { return -1; }
int lowest = history.get(0).getEnergy();
for (MissionStep step : history) {
    if (step.getEnergy() < lowest) { lowest = step.getEnergy(); }
}
return lowest;
```

- 快照放在 `execute` 之後，記錄的才是行動後的能源（預設路線 14、8、6）。
- `lowestEnergy` 起點用第一筆，不能用 0，否則永遠回傳 0。
- **為什麼沒有 `getHistory()`？** 如果提供 `public ArrayList<MissionStep> getHistory()`，外部拿到的是內部清單本身，可以寫 `mission.getHistory().clear();` 清掉日誌，或 `add` 一筆假紀錄。現在 `getStep` 只交出單筆只讀快照，`countCommands` 每次回傳新陣列，外部改不到 history。

### D3 六條路線行為比對

每條路線都從 20/0 開始，各自獨立編譯執行。

| script | 能源/樣本/行動 | 結果 | 步數/成功/拒絕/略過 | 指令次數 | 最低能源 | 電量% | 和投影片一致 |
|---|---|---|---|---|---|---|---|
| {1,1,2} | 6/5/3 | 任務成功 | 3/3/0/0 | [0,2,1,0] | 6 | 30.0 | ✓ |
| {3,9,0} | 20/0/0 | 已返回 | 3/0/2/0 | [1,0,0,1] | 20 | 100.0 | ✓ |
| {0} | 20/0/0 | 已返回 | 1/0/0/0 | [1,0,0,0] | 20 | 100.0 | ✓ |
| {2,2,2,2,2} | 10/5/5 | 任務成功 | 5/5/0/0 | [0,0,5,0] | 10 | 50.0 | ✓ |
| {1,1,1,1} | 2/6/3 | 任務成功 | 3/3/0/1 | [0,3,0,0] | 2 | 10.0 | ✓ |
| {2,1} | 12/3/2 | 任務未完成 | 2/2/0/0 | [0,1,1,0] | 12 | 60.0 | ✓ |

完整輸出：

```text
script={1, 1, 2}
=== 任務回放 ===
步驟 1: 指令=1, 結果=成功, 能源=14
步驟 2: 指令=1, 結果=成功, 能源=8
步驟 3: 指令=2, 結果=成功, 能源=6
指令次數[0..3]=[0, 2, 1, 0]
步數=3, 成功=3, 拒絕=0, 略過=0
最低能源=6
最終能源=6, 樣本數=5, 行動次數=3 -> 任務成功
電量百分比=30.0

script={3, 9, 0}
=== 任務回放 ===
步驟 1: 指令=3, 結果=能源已滿, 能源=20
步驟 2: 指令=9, 結果=無效指令, 能源=20
步驟 3: 指令=0, 結果=返回, 能源=20
指令次數[0..3]=[1, 0, 0, 1]
步數=3, 成功=0, 拒絕=2, 略過=0
最低能源=20
最終能源=20, 樣本數=0, 行動次數=0 -> 已返回
電量百分比=100.0

script={0}
=== 任務回放 ===
步驟 1: 指令=0, 結果=返回, 能源=20
指令次數[0..3]=[1, 0, 0, 0]
步數=1, 成功=0, 拒絕=0, 略過=0
最低能源=20
最終能源=20, 樣本數=0, 行動次數=0 -> 已返回
電量百分比=100.0

script={2, 2, 2, 2, 2}
=== 任務回放 ===
步驟 1: 指令=2, 結果=成功, 能源=18
步驟 2: 指令=2, 結果=成功, 能源=16
步驟 3: 指令=2, 結果=成功, 能源=14
步驟 4: 指令=2, 結果=成功, 能源=12
步驟 5: 指令=2, 結果=成功, 能源=10
指令次數[0..3]=[0, 0, 5, 0]
步數=5, 成功=5, 拒絕=0, 略過=0
最低能源=10
最終能源=10, 樣本數=5, 行動次數=5 -> 任務成功
電量百分比=50.0

script={1, 1, 1, 1}
=== 任務回放 ===
步驟 1: 指令=1, 結果=成功, 能源=14
步驟 2: 指令=1, 結果=成功, 能源=8
步驟 3: 指令=1, 結果=成功, 能源=2
指令次數[0..3]=[0, 3, 0, 0]
步數=3, 成功=3, 拒絕=0, 略過=1
最低能源=2
最終能源=2, 樣本數=6, 行動次數=3 -> 任務成功
電量百分比=10.0

script={2, 1}
=== 任務回放 ===
步驟 1: 指令=2, 結果=成功, 能源=18
步驟 2: 指令=1, 結果=成功, 能源=12
指令次數[0..3]=[0, 1, 1, 0]
步數=2, 成功=2, 拒絕=0, 略過=0
最低能源=12
最終能源=12, 樣本數=3, 行動次數=2 -> 任務未完成
電量百分比=60.0
```

正常任務日誌裡都沒有出現「任務已停止」。

### D3 教師反例：拿掉 run 的停止檢查

在副本刪掉 `if (rover.isStopped()) { break; }`，跑 `{1,1,1,1}`（第 3 筆就達標，還剩 1 筆）。

錯誤副本：

```text
=== 任務回放 ===
步驟 1: 指令=1, 結果=成功, 能源=14
步驟 2: 指令=1, 結果=成功, 能源=8
步驟 3: 指令=1, 結果=成功, 能源=2
步驟 4: 指令=1, 結果=任務已停止, 能源=2
指令次數[0..3]=[0, 4, 0, 0]
步數=4, 成功=3, 拒絕=1, 略過=0
最低能源=2
最終能源=2, 樣本數=6, 行動次數=3 -> 任務成功
電量百分比=10.0
```

恢復後（正式版）：

```text
=== 任務回放 ===
步驟 1: 指令=1, 結果=成功, 能源=14
步驟 2: 指令=1, 結果=成功, 能源=8
步驟 3: 指令=1, 結果=成功, 能源=2
指令次數[0..3]=[0, 3, 0, 0]
步數=3, 成功=3, 拒絕=0, 略過=1
最低能源=2
最終能源=2, 樣本數=6, 行動次數=3 -> 任務成功
電量百分比=10.0
```

最終狀態一樣是任務成功：Rover 守住了狀態，沒有再扣電或加樣本。但錯誤副本的日誌多了一筆「任務已停止」，拒絕從 0 變 1、略過從 1 變 0。Rover 管「停止後不再改狀態」，Mission 管「停止後不再讀、不再記」，兩個檢查各有責任。預設 `{1,1,2}` 剛好用完，抓不到這個錯，所以反例要選還有剩餘指令的路線。

### D3 任務關係圖

圖與五條線的程式證據見 `java-06/DESIGN.md` 第 3 節。Mission → Rover 是關聯、多重性 1；Mission → MissionStep 是關聯、多重性 0..*；MissionLog 對 Rover、Mission、MissionStep 都是相依。

### IntelliJ IDEA

用 IDEA 開同一個 `java-06`，Project SDK 選 JDK 21，把 `src` 標為 Sources Root，從 MissionLog 的 main 啟動。不另建 repo、不用 Maven／Gradle。

## E｜SampleCase 設計與 AI 審查

### E1 人工初版

設計內容見 `java-06/DESIGN.md` 第 4 節。這份初版在看模擬 AI 圖之前先單獨 commit（`cf23b73`「第六週 程式與SampleCase人工初版」）。

預測：容量 3，存 2 → true、存量 2；再存 2 → false、存量仍是 2。

### E2 模擬 AI 類別圖審查

找到 6 項問題：store 回傳 void、欄位 public、直接累加、缺 unload、缺剩餘空間與容量查詢、沒有容量修正。問題表（違反的需求句和看得出來的呼叫）見 `DESIGN.md` 第 4 節。這是教師自編的錯誤建議，不是真實 AI 對話。

### E3 超量反例：重現 → 最小修正 → 重測

1. 正式 src 不動，在暫存副本只改 `SampleCase.java`。
2. 把 store 的條件 `amount <= 0 || amount > getFreeSpace()` 暫時改成 `amount <= 0`，不改方法簽名。
3. 錯誤前預測：第二次存入會變 true、存量 4；接著存量 5，卸載回傳 5。

| 項目 | 正確版 | 錯誤副本 |
|---|---|---|
| 第一次存 2 | true，存量 2 | true，存量 2 |
| 超量存 2 | **false，存量 2** | **true，存量 4** |
| 再存 1 | true，存量 3 | true，存量 5 |
| 卸載 | 3 | 5 |
| 空盒卸載 | 0 | 0 |

錯誤副本輸出：

```text
第一次=true, 存量=2
超量存放=true, 存量=4
剛好裝滿=true, 存量=5
卸載=5
空盒卸載=0
```

恢復條件後（正式版 `java -cp out SampleCaseDemo`）：

```text
第一次=true, 存量=2
超量存放=false, 存量=2
剛好裝滿=true, 存量=3
卸載=3
空盒卸載=0
```

恢復後重跑 D3 兩條主任務路線 `{1,1,2}`、`{3,9,0}`，結果和上方 D3 表一樣（6/5/3 任務成功；20/0/0 已返回）。

另外補測容量修正：`new SampleCase(0)` 容量 1、`new SampleCase(9)` 容量 8；`store(0)`、`store(-1)` 都回傳 false，存量維持 0。

這個實驗只檢驗「超量檢查」一項，不代表模擬 AI 圖的所有問題都測過了。

### E4 可驗收的 Prompt

```text
請依下列需求與我的人工初版，輸出 PlantUML 類別圖，再列出設計理由與不確定處。
需求：容量在建構時修正到 1..8、新盒為空；只接受正數且放得下的整批樣本，拒絕時存量不變並讓呼叫端知道；可查容量、存量、剩餘空間；一次卸空並回傳份數，空盒回傳 0。
設計：欄位 private int capacity、private int count；方法 SampleCase(capacity:int)、store(amount:int):boolean（拒絕時回傳 false、不改 count）、getCapacity():int、getCount():int、getFreeSpace():int、unload():int；不新增任何 setter。
限制：不用繼承、介面、例外處理、record 或 Lambda。
請提出測試預期：容量 3 先存 2 再存 2、剛好填滿、存 0 與負數、卸空、空盒卸空。
不能聲稱我已實測。我的初版：（貼上 diagrams/samplecase_initial.puml）
```

本週 E2 使用的是教師模擬回覆；這段 Prompt 沒有另外送給真實 AI 取得類別圖。

## F｜修圖與課末檢核

1. **MissionLog 沒有 Rover 欄位，為什麼仍相依於 Rover？** `runMission` 用區域變數 `Rover rover = new Rover(energy, samples)` 建立並使用 Rover（讀 getEnergy 等）。只在方法裡用、沒有存成欄位，所以是相依，不是關聯。
2. **Mission 對 MissionStep 為什麼是 0..*，不是 3？** 多重性表示模型允許幾個，不是這次剛好幾個。空腳本、或第一步前 Rover 已停止時是 0 筆；`{2,2,2,2,2}` 是 5 筆。
3. **外部呼叫 execute 時，Rover 與 Mission 各守住什麼？** Rover 守住「成功或耗盡後不再改狀態，回任務已停止」；Mission 守住「停止後不再讀、不再記，指令 0 先記錄再停」。
4. **有 public getter 就一定安全嗎？** 不一定。如果回傳內部可變清單，外部可以 `getHistory().clear()` 清掉日誌或加假紀錄。要看交出去的東西能不能被改：MissionStep 沒有 setter，可以交單筆；countCommands 回傳新陣列，也安全。
5. **下週複製整個 Rover 做 HeavyRover 會有什麼問題？** 停止判斷、扣電、充電規則會重複兩份，以後改規則要改兩個地方，容易修一漏一，兩台車行為就會不一致。這是第七週用繼承的動機。

## G｜繳交與保存

- [x] main 預設腳本維持 `{1, 1, 2}`（所有換腳本、錯誤副本都在暫存資料夾做）
- [x] 三份 `.puml` 改完都重新產生 SVG（`verify_week06.ps1`）
- [x] `src` 11 檔、`diagrams` 三份 `.puml`＋`.svg`、README、DESIGN.md
- [x] 不提交 `out/`、`.class`、`.idea/`、`*.iml`、PlantUML jar
- [x] commit 1 `cf23b73`「第六週 程式與SampleCase人工初版」：src 11 檔與三份 .puml，SampleCase 人工初版在看模擬 AI 圖前先提交
- [x] commit 2 `d372ade`「第六週 報告與E2審查」：LAB_REPORT、AI_USAGE、DESIGN.md、三張 SVG，samplecase_initial.puml 加上 E2 審查 note
- [x] 遠端確認：GitHub 上 `115_11_13/java-06/DESIGN.md` 的三張圖都正常顯示
- [x] 本人電腦執行 `verify_week06.ps1`：13 項全部通過、三張 SVG 產生成功（通過 13 項，失敗 0 項）

圖片能顯示只證明可以顯示，不證明類別圖一定正確；正確性靠上面 B–E 的程式證據和實測。
