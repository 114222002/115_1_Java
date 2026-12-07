# java-03：火星探測車互動任務

第三週（115_10_16）實作。主控台讀取整數指令，讓探測車探索、掃描、充電或返回，直到樣本達標、能源耗盡或主動返回。

- `src/RoverMission.java`：本週作業（D1 探索、D2 掃描、D3 充電已完成）
- `src/EnergyStatus.java`、`SingleAction.java`、`ChargeForecast.java`、`LoopComparison.java`：課堂範例

## 規則

初始能源 20、樣本 0、行動次數 0，目標至少 5 份樣本。

| 指令 | 規則 |
|---|---|
| 1 探索 | 能源至少 6：扣 6、樣本 +2、行動 +1；不足顯示 NOT_ENOUGH_ENERGY |
| 2 掃描 | 能源至少 2：扣 2、樣本 +1、行動 +1；不足顯示 NOT_ENOUGH_ENERGY |
| 3 充電 | 未滿 20：+5 並封頂 20、行動 +1；滿電顯示 ALREADY_FULL |
| 0 返回 | 結束任務，不扣能源、不計次 |
| 其他 | UNKNOWN_COMMAND，狀態不變 |

## 環境與執行

- JDK：Temurin 21.0.13.1

在 `115_10_16/java-03` 目錄執行：

```powershell
javac --release 21 -encoding UTF-8 -d out src/*.java
java -cp out RoverMission
```

`out` 為編譯產物，已由根目錄 `.gitignore` 排除。

## 成功路線範例：輸入 1、1、2

```text
energy=20, samples=0, actionCount=0, battery=100.0
1 Explore | 2 Scan | 3 Charge | 0 Return
energy=14, samples=2, actionCount=1, battery=70.0
1 Explore | 2 Scan | 3 Charge | 0 Return
energy=8, samples=4, actionCount=2, battery=40.0
1 Explore | 2 Scan | 3 Charge | 0 Return
energy=6, samples=5, actionCount=3, battery=30.0
SUCCESS
```
