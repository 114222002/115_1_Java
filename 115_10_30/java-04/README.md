# java-04：火星探測車任務日誌

第四週（115_10_30）實作。沿用第三週的行動規則，依固定腳本執行任務，並用三條 `ArrayList` 逐步記錄指令、執行後能源與結果，最後印出回放、指令次數、摘要、最低能源與最終狀態。

- `src/MissionLog.java`：本週作業（TODO 1–5 已完成）
- `src/ArrayBasics.java`、`CommandCounter.java`、`ArrayReference.java`、`ListBasics.java`、`CollectionsDemo.java`：課堂範例；`ScriptArgs.java` 為選讀

## 環境與執行

- JDK：Temurin 21.0.13.1

在 `115_10_30/java-04` 目錄執行：

```powershell
javac -encoding UTF-8 -d out src/*.java
java -cp out MissionLog
```

要測其他路線，修改 `main` 的 `int[] script = {1, 1, 2};` 後重新編譯。`out` 為編譯產物，已由根目錄 `.gitignore` 排除。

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
