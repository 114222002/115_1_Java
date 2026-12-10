# 第八週 java-08：覆寫與多型基礎

姓名：陳俊彰　學號：A114222002

## 完成度

| 項目 | 狀態 |
|---|---|
| TODO 1 `Rover.explore()` 改用 `exploreYield()` | 完成 |
| TODO 2 `HeavyRover` 覆寫 `exploreYield()` 回 3 | 完成 |
| TODO 3 `CompareMissions` 兩車兩任務 | 完成 |
| TODO 4 `HeavyRover` 覆寫 `execute`，指令 4 → `drill` | 完成 |
| HeavyRoverTry 15 行、DrillMissionTry 14 行 | 全部「相符」 |
| E 段 AI 審查（ai-check） | 完成：[AI] 原文 → [fix] 最小修正 |
| F1 UML `diagrams/dispatch_practice` | 完成 |
| 課後作業 路線 A SurveyRover（transfer） | 完成 |

## 資料夾

- `src/`：examples 三檔（Member、VipMember、MemberDemo）＋ starter 八檔，共 11 檔。
- `ai-check/`：E 段三檔（本人完成的 Rover、HeavyRoverTry、模擬 AI 的 HeavyRover 及修正），單獨編譯。
- `experiments/B3/`：B3 `super.describe()` 副本；`experiments/D5/`：D5 本人測試入口。
- `transfer/`：課後作業 SurveyRover 與測試入口。
- `diagrams/`：`dispatch_practice.puml` 與 `.svg`。

## main 入口與執行（在 java-08）

JDK：Temurin 21（`D:\jdk\jdk-21.0.13.1+2`）。

```powershell
javac -encoding UTF-8 -d out src/*.java
java -cp out MemberDemo
java -cp out MissionLog
java -cp out HeavyRoverTry
java -cp out CompareMissions
java -cp out DrillMissionTry

# E 段（分開編譯）
javac -encoding UTF-8 -d ai-check/out ai-check/*.java
java -cp ai-check/out HeavyRoverTry

# D5 本人測試入口
javac -encoding UTF-8 -d out-d5 src/Rover.java src/HeavyRover.java src/Mission.java src/MissionStep.java experiments/D5/EdgeCaseTry.java
java -cp out-d5 EdgeCaseTry

# 課後作業
javac -encoding UTF-8 -d out-transfer src/Rover.java src/Mission.java src/MissionStep.java transfer/*.java
java -cp out-transfer SurveyRoverTry
```

不提交：`out*/`、`.class`、`.idea/`、`*.iml`、PlantUML jar。
