# 停車場計費系統（物件導向程式設計 期末專題）

組員：陳俊彰（US-1 進場）、陳俊憲（US-2 出場繳費）、陳禹寰（US-3 查詢）

- 規格、AC、類別圖：[`spec.md`](spec.md)
- AI 使用紀錄：[`AI_USAGE.md`](AI_USAGE.md)

## 執行

在本資料夾（有 `src` 的那一層）：

```powershell
javac -encoding UTF-8 -d out src/*.java
java -cp out AcceptanceCheck
java -cp out DemoScenario
```

`AcceptanceCheck` 應印出 `=== 通過 12 / 12 條 ===`。`DemoScenario` 是 G2 展示用的固定劇本。

## 檔案與負責人

| 檔案 | 內容 | 負責人 |
|---|---|---|
| `Vehicle`、`Car`、`Motorcycle`、`ElectricCar` | 抽象類別與三種車（費率依車種） | 陳俊憲 |
| `Parker`、`Visitor`、`MonthlyMember` | 介面與兩種身分（付費依身分） | 陳俊憲 |
| `ParkingRecord`、`ParkResult` | 一筆停車紀錄、一次操作的結果 | 陳俊彰 |
| `ParkingLot.enter` | 進場與檢查順序（US-1） | 陳俊彰 |
| `ParkingLot.exit` | 出場計費（US-2） | 陳俊憲 |
| `ParkingLot.carLines`／`printCars`（過載） | 查詢（US-3） | 陳禹寰 |
| `AcceptanceCheck` | 每條 AC 一個方法 | 各自負責自己故事的 `acXX` |
| `DemoScenario` | 展示劇本 | 陳禹寰 |

不提交：`out/`、`.class`、`.idea/`、`*.iml`。
