# 第九週 java-09：抽象類別與介面

姓名：陳俊彰　學號：A114222002

## 完成度

| 項目 | 狀態 |
|---|---|
| TODO 1 StandardRover 覆寫 `exploreYield()` 回 2 | 完成 |
| TODO 2 Rover 改 `abstract class`，`exploreYield()` 改抽象方法 | 完成 |
| TODO 3a–3c SampleSource 介面；Rover、SampleTray 實作 | 完成 |
| TODO 4 `SampleReport.print(String, SampleSource)`，SampleReportDemo 三行 | 完成 |
| 回歸檢查：CompareMissions 與第八週相同、HeavyRoverTry 15 行相符 | 完成 |
| 課後作業 SampleBatch、SampleBatchDemo | 完成 |
| 選做 匿名類別固定來源 AnonymousSourceDemo | 完成 |

## 資料夾

- `src/`：starter 12 檔＋課後作業 2 檔（SampleBatch、SampleBatchDemo）＋選做 1 檔（AnonymousSourceDemo），共 15 檔。
- `examples/`：三個範例的 9 個 Java 檔（Parcel 系列、Weighable 系列、FixtureDemo），和 src 分開編譯。
- 編譯實驗與 AI 審查都在 `experiments/`、`ai-check/` 副本做，依老師要求不提交；過程與輸出記在 LAB_REPORT、AI_USAGE。

## 執行（在 java-09）

JDK：Temurin 21（`D:\jdk\jdk-21.0.13.1+2`）。

```powershell
javac -encoding UTF-8 -d out src/*.java
java -cp out MissionLog
java -cp out CompareMissions
java -cp out HeavyRoverTry
java -cp out SampleReportDemo
java -cp out SampleBatchDemo
java -cp out AnonymousSourceDemo

javac -encoding UTF-8 -d out-examples examples/*.java
java -cp out-examples ParcelDemo
java -cp out-examples ScaleDemo
java -cp out-examples FixtureDemo
```

不提交：`out*/`、`.class`、`experiments/`、`ai-check/`、`.idea/`、`*.iml`。
