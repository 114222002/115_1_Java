# java-05：把任務日誌設計成物件

第五週（115_11_06）實作。行動規則與第四週相同，改用一條 `ArrayList<MissionStep>` 保存日誌：每讀一筆指令就在行動後建立一個 `MissionStep` 物件。

## 類別責任

| 類別 | 責任 | main |
|---|---|---|
| `MissionStep` | 保存已發生的一步（指令、行動後能源、結果），建立後只讀；`isSuccessful()` 判斷這一步是否成功 | 無 |
| `MissionLog` | 依固定腳本推進任務、保存 history、印出回放／指令次數／摘要／最低能源／終態 | 有（作業入口） |
| `StepCard` | 範例：兩欄的一步紀錄（指令、能源） | 無 |
| `RoverBattery` | 範例：私有能源，只能透過 explore／charge 照規則改變 | 無 |
| `CreateStepDemo`、`BatteryDemo`、`ReferenceDemo`、`SnapshotDemo` | 課堂範例入口 | 有 |

## 環境與執行

- JDK：Temurin 21.0.13.1

在 `115_11_06/java-05` 目錄執行：

```powershell
javac -encoding UTF-8 -d out src/*.java
java -cp out MissionLog
```

範例：`java -cp out CreateStepDemo`（換成 BatteryDemo、ReferenceDemo、SnapshotDemo）。StepCard、RoverBattery、MissionStep 沒有 main，不要直接執行。`out` 已由根目錄 `.gitignore` 排除。

## 預設腳本 {1, 1, 2} 的預期輸出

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

## 完成情況

- 已完成：MissionStep TODO 1–3、MissionLog TODO 4–6、E1 兩物件檢查、六條路線、F1–F3。
- 未完成：選做（SampleCase 實作、只顯示成功步驟報表、Rover 責任表）。
