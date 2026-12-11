# 第十週 java-10：過載與多型

姓名：陳俊彰　學號：A114222002

## 完成度

| 項目 | 狀態 |
|---|---|
| TODO 1 `SampleReport.print(String, Rover)` 車輛詳報（樣本數＋能源） | 完成 |
| TODO 2 SampleReportDemo 先觀察變化，再改用 `SampleSource` 參考，三行恢復共用格式 | 完成 |
| TODO 3 `print(String, int)` 手動清點；共用版改成轉交 int 版 | 完成 |
| TODO 4 SampleOverloadDemo 同一台車兩種參考，並排六行 | 完成 |
| 回歸檢查：CompareMissions（6/5/3、8/6/2）、MissionLog、HeavyRoverTry 15 行相符 | 完成 |
| D 模擬 AI 除錯（ai-check 副本）：刪掉 instanceof 那個 if，同入口重測 | 完成 |
| 課後作業：單參數 `print(SampleSource)` 與 QuickSampleDemo | 完成 |

## 資料夾

- `src/`：starter 13 檔＋課後作業 1 檔（QuickSampleDemo），共 14 檔。課後作業的單參數版直接加在課堂完成版的 SampleReport 裡。
- `examples/`：會員短例 MemberOverloadDemo（一個檔案三個類別），和 src 分開編譯。
- 編譯實驗與 AI 除錯在 `experiments/`、`ai-check/` 副本做，依老師要求不提交；過程與輸出記在上一層的 LAB_REPORT、AI_USAGE。

## 執行（在 java-10）

```powershell
javac -encoding UTF-8 -d out src/*.java
java -cp out CompareMissions
java -cp out SampleReportDemo
java -cp out SampleOverloadDemo
java -cp out QuickSampleDemo

javac -encoding UTF-8 -d out-examples examples/*.java
java -cp out-examples MemberOverloadDemo
```

不提交：`out*/`、`.class`、`experiments/`、`ai-check/`、`.idea/`、`*.iml`。
