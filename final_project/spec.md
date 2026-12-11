# 停車場計費系統｜規格 v1.0

組員：陳俊彰、陳俊憲、陳禹寰

## 0. 團隊約定（全組同意）

1. 只用第 1–10 週教過的語法；主控台程式，不做 GUI、資料庫、網路、檔案。
2. **先改規格，再改程式**；規格沒寫的不做。
3. 一次只請 AI 做**一個使用者故事**，並貼上這個故事的 AC 和本份約定。
4. commit 前執行 `AcceptanceCheck`，全部 PASS 才能 commit。
5. AI 寫的程式，負責人要能逐行解釋；每次使用都記進 `AI_USAGE.md`。

## 1. 背景

社區停車場有汽車、機車、電動車進出，管理員用紙本記錄進場時間，出場時常算錯停車費，也不清楚場內還有幾個空位。本系統讓管理員登記進場與出場，依車種與身分自動計算停車費，並查詢場內車輛。

## 2. 規則

| 編號 | 規則 |
|---|---|
| R1 | 每小時費率：汽車 40 元、機車 10 元、電動車 30 元 |
| R2 | 停車時數 = 出場時 − 進場時；**未滿 1 小時以 1 小時計**（同一時進出也算 1 小時） |
| R3 | 身分：臨停付全額；月租會員停車不另收費（費用 0 元） |
| R4 | 停車場共 3 個車位，不分車種；出場後車位立即釋出 |
| R5 | 進場時依「同車牌已在場內 → 車位已滿」順序檢查，只回報第一個原因 |
| R6 | 被拒絕的操作不改變任何資料 |

## 3. 使用者故事與 AC

驗收用車輛：汽車 `ABC-1234`、`CAR-5678`、`VIP-0001`（月租會員）；機車 `MOT-001`；電動車 `EV-0001`。每條 AC 都從「3 個車位、場內沒有車」開始。

### US-1 進場（負責人：陳俊彰）

> 身為停車場管理員，我要登記車輛進場，以便知道場內有哪些車、還剩幾個車位。

| AC | 前提 | 操作 | 預期 |
|---|---|---|---|
| AC-1.1 | 場內沒有車 | 第 9 時汽車 `ABC-1234` 臨停進場 | 「成功：ABC-1234 汽車 進場，第9時，車位剩 2 個」 |
| AC-1.2 | `ABC-1234` 已在場內 | `ABC-1234` 再次進場 | 「拒絕：ABC-1234 已在場內」；場內車數仍為 1 |
| AC-1.3 | 場內已停 3 台 | 第 4 台 `CAR-5678` 進場 | 「拒絕：車位已滿」；場內車數仍為 3 |
| AC-1.4 | 車位已滿，且 `ABC-1234` 在場內 | `ABC-1234` 再次進場 | 依 R5 回報「拒絕：ABC-1234 已在場內」 |

### US-2 出場繳費（負責人：陳俊憲）

> 身為停車場管理員，我要登記車輛出場並算出停車費，以便當場收費、釋出車位。

| AC | 前提 | 操作 | 預期 |
|---|---|---|---|
| AC-2.1 | 汽車 `ABC-1234` 第 9 時臨停進場 | 第 12 時出場 | 「成功：ABC-1234 出場，停 3 小時，費用 120 元」；車位回到 3 個 |
| AC-2.2 | 機車 `MOT-001` 第 9 時臨停進場 | 第 9 時出場 | 未滿 1 小時以 1 小時計：「成功：MOT-001 出場，停 1 小時，費用 10 元」 |
| AC-2.3 | 汽車 `VIP-0001`（月租會員）第 9 時進場 | 第 15 時出場 | 「成功：VIP-0001 出場，停 6 小時，費用 0 元」 |
| AC-2.4 | 場內只有 `ABC-1234` | `XYZ-999` 出場 | 「拒絕：查無車輛 XYZ-999」；場內車數仍為 1 |
| AC-2.5 | 電動車 `EV-0001` 第 10 時臨停進場 | 第 12 時出場 | 停 2 小時，費用 60 元 |

### US-3 查詢（負責人：陳禹寰）

> 身為停車場管理員，我要查看目前場內的車輛，以便掌握車位狀況、找到特定車種。

| AC | 前提 | 操作 | 預期 |
|---|---|---|---|
| AC-3.1 | `ABC-1234` 第 9 時臨停進場，`MOT-001` 第 10 時月租進場 | 查詢全部 | 依進場先後兩行：「ABC-1234 汽車｜臨停｜第9時進場」「MOT-001 機車｜月租會員｜第10時進場」 |
| AC-3.2 | 場內有汽車 `ABC-1234`、機車 `MOT-001`、汽車 `CAR-5678` | 查詢「汽車」 | 只列 `ABC-1234`、`CAR-5678` 兩行 |
| AC-3.3 | 場內沒有車 | 查詢全部；查詢「機車」 | 「目前場內沒有車輛」；「目前場內沒有機車」 |

**驗收程式**：`src/AcceptanceCheck.java`，每條 AC 對應一個方法（AC-1.4 → `ac14()`），執行結果須為 `通過 12 / 12 條`。

## 4. 訊息格式、輸入契約、不做的事

**訊息格式**

- 進場成功：`成功：<車牌> <車種> 進場，第<H>時，車位剩 <N> 個`
- 出場成功：`成功：<車牌> 出場，停 <T> 小時，費用 <F> 元`
- 拒絕：`拒絕：<原因>`
- 列表一行：`<車牌> <車種>｜<身分>｜第<H>時進場`
- 查詢沒有結果：`目前場內沒有車輛`／`目前場內沒有<車種>`

**輸入契約**：時間是 0～23 的整數（整點），進出都在同一天；出場時間不早於進場時間；車輛與身分由程式建立，不從鍵盤輸入。契約外的情況本版不處理。

**不做的事**：跨日停車、分鐘計費、預約車位、依車種分區、發票、登入、存檔、GUI。

## 5. 設計

```mermaid
classDiagram
    class Vehicle {
        <<abstract>>
        -plate : String
        +getPlate() String
        +getTypeName() String
        +getHourlyRate() int
        +calculateFee(hours : int) int
        +getLabel() String
    }
    class Car {
        +getHourlyRate() int
    }
    class Motorcycle {
        +getHourlyRate() int
    }
    class ElectricCar {
        +getHourlyRate() int
    }
    class Parker {
        <<interface>>
        +getTypeName() String
        +applyDiscount(fee : int) int
    }
    class Visitor {
        +applyDiscount(fee : int) int
    }
    class MonthlyMember {
        -memberId : String
        +applyDiscount(fee : int) int
    }
    class ParkingRecord {
        -vehicle : Vehicle
        -parker : Parker
        -entryHour : int
        +hoursUntil(exitHour : int) int
    }
    class ParkingLot {
        -capacity : int
        -parked : ArrayList~ParkingRecord~
        +enter(v : Vehicle, p : Parker, hour : int) ParkResult
        +exit(plate : String, hour : int) ParkResult
        +carLines() ArrayList~String~
        +carLines(typeName : String) ArrayList~String~
        +printCars() void
        +printCars(typeName : String) void
    }
    class ParkResult {
        -success : boolean
        -message : String
        -fee : int
    }
    Vehicle <|-- Car
    Vehicle <|-- Motorcycle
    Vehicle <|-- ElectricCar
    Parker <|.. Visitor
    Parker <|.. MonthlyMember
    ParkingLot "1" o-- "0..*" ParkingRecord : parked
    ParkingRecord --> "1" Vehicle
    ParkingRecord --> "1" Parker
    ParkingLot ..> ParkResult : 回傳
```

說明：`Vehicle` 的 `getTypeName()`、`getHourlyRate()` 是抽象方法；`Car` 回 40、`Motorcycle` 回 10、`ElectricCar` 回 30；`Visitor` 回傳原價、`MonthlyMember` 回傳 0。同一張圖的 PlantUML 原始檔在 `diagrams/class_diagram.puml`。

| 規格裡的句子 | 設計 | 理由 |
|---|---|---|
| 「每小時費率**依車種**」（R1） | 抽象類別 `Vehicle`，`Car`、`Motorcycle`、`ElectricCar` 各自覆寫 `getHourlyRate()` | 三種車共用車牌與「時數 × 費率」的算法，只有費率不同；新增車種只要多寫一個子類別，`ParkingLot` 不用改 |
| 「付費方式**依身分**」（R3） | 介面 `Parker`，`Visitor`、`MonthlyMember` 實作 `applyDiscount()` | 臨停和會員沒有共同資料要繼承，只是都要回答「實際付多少」 |
| 場內不同車種、不同身分的車停在一起 | `ArrayList<ParkingRecord>`，每筆紀錄裡放 `Vehicle` 與 `Parker` | 同一個清單裝得下三種車、兩種身分，計費時依實際物件呼叫各自的版本（多型） |
| 「查詢全部」與「查詢某車種」 | `carLines()`／`carLines(String)`、`printCars()`／`printCars(String)` 過載 | 同一個動作、不同條件，用同一個名稱 |

## 版本紀錄

| 版本 | 變更 |
|---|---|
| v1.0 | G1 規格：US-1～US-3，12 條 AC |
