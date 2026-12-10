# 第六週 java-06：用類別圖分配責任

姓名：陳俊彰　學號：A114222002

## 四個類別的責任

| 類別 | 保存什麼 | 負責什麼 |
|---|---|---|
| Rover | energy、samples、actionCount | 探索／掃描／充電規則；成功或耗盡後 `execute` 回「任務已停止」且不改狀態 |
| Mission | rover、history、returned | 逐筆執行腳本、記錄 MissionStep、指令 0 返回、停止後不再讀不再記、摘要數值 |
| MissionStep | command、energy、result | 一步行動後的只讀快照、`isSuccessful` |
| MissionLog | （沒有物件欄位） | 固定腳本、建立 Rover 與 Mission、印報表；程式入口 |

## 執行入口

| 入口 | 用途 |
|---|---|
| `MissionLog` | 完整任務（預設腳本 `{1, 1, 2}`） |
| `RoverDemo` | 只示範 Rover |
| `RelationDemo` | 範例：共享電池（關聯／相依） |
| `SampleCaseDemo` | 作業 E：樣本盒驗收 |

## 編譯與執行（在 java-06 資料夾）

```powershell
java -version
javac -encoding UTF-8 -d out src/*.java
java -cp out MissionLog
java -cp out RoverDemo
java -cp out RelationDemo
java -cp out SampleCaseDemo
```

JDK：Temurin 21（本人電腦 `D:\jdk\jdk-21.0.13.1+2`）。

## 產生類別圖

```powershell
cmd /c "java -jar D:\tools\plantuml.jar -charset UTF-8 -tsvg diagrams\*.puml"
```

`.puml` 是原始碼，`.svg` 是產出；改圖只改 `.puml`，再重新產生。

## 檔案說明

- `src/`：starter 五檔（Mission、MissionLog、MissionStep、Rover、RoverDemo）＋ examples 六檔（Battery、Lamp、Charger、RelationDemo、SampleCase、SampleCaseDemo），共 11 檔。
- examples 六檔：本人沒有取得老師的原始檔，依第六週投影片的規格與預期輸出重寫，輸出已和投影片逐行比對一致。
- 不提交：`out/`、`.class`、`.idea/`、`*.iml`、PlantUML jar。
