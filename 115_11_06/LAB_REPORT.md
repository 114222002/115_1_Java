# 第五週 LAB_REPORT：把任務日誌設計成物件

姓名：陳俊彰　學號：A114222002　實際上課日期：115_11_06　實際 JDK：java／javac 21.0.13.1（Temurin）

> 說明：本報告依第五週投影片標示的講義題號 A–H 整理。

## A｜取回與動機

- 本機 repo：`D:\115_1_Java`；當日專案：`115_11_06/java-05`；開工前取回的 commit：（701f34e）。
- `java -version`：openjdk version "21.0.13.1"（Temurin-21.0.13.1+2）；`javac -version`：javac 21.0.13.1。
- 上週三條平行清單的風險：若第 2 步漏了 `energyLog.add(energy)`，energyLog 變成 [14, 6]，索引 1 會把第 3 步的 6 配給第 2 步，索引 2 讀 energyLog 會越界。三條清單只靠「同一個索引」配對，沒有任何東西保證它們屬於同一步；本週改成一步一個 MissionStep 物件。

## B｜類別、建構子與 this

### B1 一行程式的三個角色

`StepCard first = new StepCard(1, 14);`

- `StepCard`：類別，規定物件的欄位與方法，也是變數的型態。
- `new StepCard(1, 14)`：建立一個新物件並呼叫建構子，把 1 與 14 存進欄位。
- `first`：參考變數，存的是找到那個物件的參考值，不是整個物件。只寫 `StepCard first;` 只有變數、還沒有物件。
- `this.energy = energy;`：左邊是目前物件的欄位，右邊是這次傳進來的參數。若寫成 `energy = energy;` 只是把參數指定給自己，欄位仍是預設值 0。

### B2 兩次 new 的預測與實際

| 時間點 | first 的 command／energy | second 的 command／energy |
|---|---|---|
| 第一個 new 完成 | 1／14 | 尚未建立 |
| 第二個 new 完成 | 1／14（不被覆蓋） | 2／12 |

預測輸出與實際輸出相同：

```text
第一次=1/14
第二次=2/12
同一個物件=false
```

兩次 new 就是兩個物件，各有自己的欄位。

### B3 編譯錯誤二選一（兩題都在副本做過，已恢復註解）

| 副本修改 | 預測 | 實際關鍵訊息 | 原因 |
|---|---|---|---|
| 取消 `first.energy = 99;` | 編譯失敗 | `error: energy has private access in StepCard` | energy 是 private，其他類別不能直接存取 |
| 取消 `StepCard empty = new StepCard();` | 編譯失敗 | `error: constructor StepCard in class StepCard cannot be applied to given types; required: int,int found: no arguments` | 已宣告有參數建構子，編譯器不再自動補無參數建構子 |

### static 與實例成員

`main` 是 static，屬於類別，JVM 不必先 new 就能從這裡開始；`command`、`energy` 欄位與 `getEnergy()` 屬於每個物件，first 存 1/14、second 存 2/12 各一份。若欄位誤加 static，所有物件共用同一格，後建立的 second 會把 first 的值蓋掉。

## C｜封裝

BatteryDemo 預測與實際相同：

| 呼叫順序 | 回傳值 | 能源 |
|---|---|---|
| low 從 5 開始 explore() | false | 5 |
| low.charge() | true | 10 |
| low.explore() | true | 4 |
| edge 從 19 開始 charge() | true | 20 |
| edge 再 charge() | false | 20 |

```text
探索=false, 能源=5
充電=true, 能源=10
探索=true, 能源=4
充至上限=true, 能源=20
已充滿=false, 能源=20
```

- 外部不能直接改 energy，只能透過 explore()、charge()，扣電與封頂規則只寫一次；拒絕時不改值。
- 若開放 `setEnergy(999)`，每個呼叫端都要自己檢查範圍，規則就分散了。private 只限制存取位置，不會自動檢查數值範圍。
- 「目前狀態」與「歷史紀錄」需求不同：RoverBattery 代表現在的能源，要能改；StepCard／MissionStep 代表已發生的一步，建立後只讀，不提供 setter。不提供 setter 是這次需求的選擇，不是所有類別都禁止。

### C1 C# 與 Java 欄位修飾字

| 類別裡的欄位 | C# | Java |
|---|---|---|
| `private int energy;` | 只有類別內可用 | 只有類別內可用 |
| 省略修飾字 `int energy;` | 預設 private | 套件存取，同一套件都能讀寫 |
| 外部讀、內部改 | `public int Energy { get; private set; }` | private 欄位 + `getEnergy()` + `explore()`／`charge()` |

C# 省略修飾字等於 private，同樣寫法搬到 Java 會變成同套件可讀寫；StepCard 與 CreateStepDemo 都在預設套件，刪掉 private 後 `first.energy = 99;` 就能編譯並改值。Java 也沒有 `{ get; }` 屬性語法，要寫 getter 方法。

## D｜參考與快照

### D1 ReferenceDemo

```text
first ──┐
        ├──▶ [ 電池 A 能源=14 ]
alias ──┘
other ─────▶ [ 電池 B 能源=20 ]
```

預測與實際相同：

```text
建立別名後=14/20
同一個參考=true
扣除能源後=8
方法內新物件的能源=1
重新指定參考後=8
```

Java 一律傳值；物件參數拿到的是參考值的副本。透過副本呼叫 explore() 改的是同一顆電池，呼叫端看得到（14→8）；在方法內把參數改指向新物件，只改到區域變數，呼叫端仍是 8。數值相同不等於同一個物件。

### D2 IntelliJ IDEA 三檔合作

以 IDEA 開啟 `java-05`，確認 Project SDK 與 `src` 為 Sources Root，從 SnapshotDemo 的 main 執行（不是 StepCard 或 RoverBattery）。IDEA 實際操作：已用 IntelliJ IDEA 開啟 java-05，從 SnapshotDemo 的 main 執行，輸出與終端機相同。

### D3 SnapshotDemo

```text
指令=1, 能源=14
指令=3, 能源=19
目前能源=19
各自獨立的紀錄=true
```

`new StepCard(...)` 建立新物件並複製當下的 int；`history.add(...)` 把參考放到清單尾端，不會複製物件；`history.get(i)` 取回同一個物件，不會再 new。若兩次 add 的是同一顆電池，清單不會自動複製，兩個索引會指向同一顆電池。

## E｜作業實作

### E1 MissionStep（TODO 1–3）與兩物件檢查

- TODO 1：建構子用 `this.command = command;` 等三行保存三個參數。
- TODO 2：三個 getter 回傳本物件欄位，不印也不改。
- TODO 3：`return "成功".equals(result);` 以內容比較。

兩物件檢查（暫放 main 最前面，記錄後已移除）：

```text
1/14/成功/true
2/12/能源不足/false
```

建立 second 後 first 沒被覆蓋（欄位沒有 static）；first 的結果用 `new String("成功")`，內容相同但參考不同，仍得 true（有用 equals）。

### E2 MissionLog（TODO 4–6）

- TODO 4：switch 之後 `history.add(new MissionStep(command, energy, result));`，行動完成後才建立，energy 才是行動後的值；成功、拒絕、無效、返回都記。
- TODO 5：`for (int i = 0; i < history.size(); i++)`，先 `history.get(i)` 取物件，再用 getter 組出「步驟 i+1: 指令=…, 結果=…, 能源=…」。
- TODO 6：走訪 history，`isSuccessful()` 為 true 時 ok++，`"返回".equals(step.getResult())` 時 returned++。

### E3 六條路線驗收（每條從 20/0 開始）

| script | 預期 能源/樣本/成功行動、結果 | 本人實際 | 步數/成功/拒絕/略過 | 指令次數 | 最低能源 | 相符 |
|---|---|---|---|---|---|---|
| {1,1,2} | 6/5/3 任務成功 | 6/5/3 任務成功 | 3/3/0/0 | [0,2,1,0] | 6 | 是 |
| {3,9,0} | 20/0/0 已返回 | 20/0/0 已返回 | 3/0/2/0 | [1,0,0,1] | 20 | 是 |
| {0} | 20/0/0 已返回 | 20/0/0 已返回 | 1/0/0/0 | [1,0,0,0] | 20 | 是 |
| {2,2,2,2,2} | 10/5/5 任務成功 | 10/5/5 任務成功 | 5/5/0/0 | [0,0,5,0] | 10 | 是 |
| {1,1,1,1} | 2/6/3 任務成功 | 2/6/3 任務成功 | 3/3/0/1 | [0,3,0,0] | 2 | 是 |
| {2,1} | 12/3/2 任務未完成 | 12/3/2 任務未完成 | 2/2/0/0 | [0,1,1,0] | 12 | 是 |

完整輸出：

![第五週驗證](screenshots/week05_verify_1.png)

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

已恢復 {1,1,2}。

教師固定狀態示範（本人複驗）：

| 初始 energy/samples；script | 結果 | 日誌筆數 | 最低能源 |
|---|---|---|---|
| 5/0；{1,3,0} | 10/0/1 已返回 | 3 | 5 |
| 2/4；{2} | 0/5/1 任務成功（達標優先於耗盡） | 1 | 0 |
| 0/0；{3,1} | 0/0/0 能源耗盡 | 0（略過 2） | 無紀錄 |
| 20/5；{1} | 20/5/0 任務成功 | 0（略過 1） | 無紀錄 |
| 20/0；{} | 20/0/0 任務未完成 | 0 | 無紀錄 |

## F｜設計與反例

### F1 樣本運送盒設計卡（紙上設計，未實作）

| 設計卡欄位 | 內容 |
|---|---|
| 類別名稱與責任 | `SampleCase`：管理一個運送盒的容量與目前存量；不負責探索、能源或輸出文字 |
| 欄位 | `private int capacity`（1～8）、`private int count`（0～capacity）；剩餘空間可由 capacity − count 算出，不另存 |
| 建構子 | `SampleCase(int capacity)`：小於 1 設為 1、大於 8 設為 8；count 從 0 開始 |
| 公開方法 | `boolean store(int amount)`：amount ≤ 0 或大於剩餘空間就整批拒絕、存量不變、回傳 false；否則存入並回傳 true。`int unloadAll()`：回傳目前存量並把存量設為 0（空盒回傳 0）。`int getCount()`、`int getCapacity()`、`int getRemaining()` 只查詢 |
| 不提供的方法與恆成立條件 | 不提供 `setCount`、`setCapacity` 或任何印字方法；恆成立 1 ≤ capacity ≤ 8、0 ≤ count ≤ capacity |
| 測試呼叫（容量 3） | `store(2)` → true，存量 2、剩 1；`store(2)` → false，存量仍 2；`store(1)` → true，存量 3（剛好滿）；`unloadAll()` → 3，存量 0；`unloadAll()` → 0 |

以上為紙上推論，未實際執行。

### F2 審查模擬 AI 建議（教師自編）

| 偏差 | 違反哪句需求 | 哪個呼叫看得出來 |
|---|---|---|
| 欄位 `public` | 不能任意改寫存量 | `box.count = -1;` 能編譯，存量變成 -1 |
| 建構子沒有修正容量 | 容量範圍 1～8，超出改為最接近的合法值 | `new SampleCase(0)` 容量是 0；`new SampleCase(9)` 容量是 9 |
| `store` 沒拒絕非正數 | 每次存入要大於 0 | `store(-1)` 讓存量變少 |
| `store` 沒檢查剩餘空間 | 空間不夠要整批拒絕、存量不變 | 容量 3，`store(2)` 兩次 → count 變 4 |
| `store` 回傳 void | 呼叫者要知道是否存入成功 | `boolean ok = box.store(1);` 無法編譯 |
| 缺少卸空與剩餘空間查詢 | 可查剩餘空間；返航時一次卸空並取得份數 | 沒有 `unloadAll()`、`getRemaining()` 可呼叫 |

改寫後的 Prompt：

> 請設計 `SampleCase`，責任是管理一個樣本運送盒的容量與目前存量。建構規則：容量小於 1 時設為 1，大於 8 時設為 8，新盒子存量為 0。公開方法：`boolean store(int amount)`，amount 必須大於 0 且不超過剩餘空間，否則整批拒絕、存量不變並回傳 false，成功回傳 true；`int unloadAll()` 回傳卸下的份數並把存量歸零，空盒回傳 0；`int getCount()`、`int getCapacity()`、`int getRemaining()` 只查詢。不要提供：任何可任意改寫存量或容量的 setter，也不要在類別內印出文字。限制：本週一般 Java class、private 欄位、單一建構子，不用 record、繼承、Lambda 或例外處理。請列出測試呼叫與預期：容量 3 時存 2、再存 2（拒絕）、存 1（剛好滿）、卸空得 3、再卸空得 0；`store(0)` 與 `store(-1)` 拒絕；`new SampleCase(0)` 容量為 1、`new SampleCase(9)` 容量為 8；兩個盒子各自存入互不影響。不得聲稱我已經實測。

（Prompt 為本人設計，未送出給 AI 服務，以上預期為紙上推論。）

### F3 模擬錯誤三選一：選項 2「固定代碼用 == 就好」

| 證據 | 本人紀錄 |
|---|---|
| 選項與預測 | 選項 2：把 MissionStep 的 `isSuccessful()` 改成 `return result == "成功";`。預測 E1 的 `new String("成功")` 內容相同但參考不同，第一筆會變 false |
| 錯誤副本結果 | `1/14/成功/false`、`2/12/能源不足/false`，第一筆的結果明明是「成功」卻判斷成 false |
| 最小修正與理由 | 拒絕此建議，改回 `return "成功".equals(result);`。`==` 比的是兩個參考是否同一個物件，字串常值可能碰巧共用而通過，但內容相同、物件不同時就會錯；比較內容一定要用 equals |
| 修正後反例結果 | `1/14/成功/true`、`2/12/能源不足/false` |
| 修正後 {1,1,2} | 6/5/3 任務成功，見 E3 完整輸出 |
| 修正後 {3,9,0} | 20/0/0 已返回，見 E3 完整輸出 |

補充：錯誤版跑 {1,1,2} 時摘要仍正確，因為 MissionLog 傳入的 "成功" 是字串常值，剛好共用同一個物件；只測最後結果抓不到這個錯，必須用 `new String` 製造反例。

### F4 反思

1. 只讀與可改：MissionStep 記錄已經發生的一步，歷史不應被改寫，所以建立後只讀；SampleCase 的存量本來就會變，所以可以改，但只能透過 store／unloadAll，規則集中在方法裡。
2. 只測最後能源不能證明每筆快照都對：例如把同一顆電池存兩次，最後能源一樣是 19，但第 1 筆也變成 19，歷史已經錯了；要逐筆讀回放才看得出來。
3. 傳入值與建立時機由呼叫端 MissionLog 負責：MissionStep 只保存收到的值，如果在探索前就建立，會記下扣電前的 20；即使欄位是 private、數值在合法範圍，歷史仍然記錯，所以要在行動完成後才 new。

## G｜課末檢核

1. `MissionStep step` 只宣告一個參考變數，還沒有物件；`new MissionStep(...)` 才真正建立物件並執行建構子。
2. `this.energy` 是目前物件的欄位；參數 `energy` 是這次呼叫傳進來的值。
3. main 由 JVM 直接從類別啟動，所以是 static；MissionStep 的資料每一步都不同，必須每個物件各存一份，所以不能 static。
4. 不會。add 只存參考，加同一個物件兩次，清單裡兩個索引指向同一個物件。
5. MissionStep 保存一筆已發生的紀錄；MissionLog 推進腳本、保存歷史並產生報表；RoverBattery 管理能源並只允許照規則改變。

## H｜保存與繳交

- 正式 src 為正確版：欄位不加 static、用 equals；script 已恢復 {1,1,2}；E1 暫時輸出已移除。共 8 個 Java 檔。
- GitHub repo／作業目錄：https://github.com/114222002/115_1_Java ／ `115_11_06/java-05`；最終 commit：（Push 後填 7 碼）。
- 新副本驗證：（在 `D:\115_1_Java-check` Pull 後填：JDK 21.0.13.1、編譯成功、回放能源 14、8、6，6/5/3 任務成功，電量百分比=30.0）。
