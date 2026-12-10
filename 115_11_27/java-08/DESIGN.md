# 第八週設計說明（DESIGN.md）

姓名：陳俊彰　學號：A114222002

## F1 類別圖：覆寫的位置

![覆寫與派送類別圖](diagrams/dispatch_practice.svg)

- Rover 補 `# exploreYield() : int`（預設回 2），保留 `- explore() : String`；explore 改呼叫 exploreYield。
- HeavyRover 補同簽名的 `# exploreYield() : int`（@Override，回 3）與 `+ execute(command : int) : String`（@Override，指令 4 交給 drill，其他交回 `super.execute`）。
- 繼承箭頭指向 Rover；Mission 的欄位仍是 `- rover : Rover`，沒有新增 Mission → HeavyRover 的線，因為 Mission 的程式完全沒用到 HeavyRover。

## 為什麼這樣分配

| 誰 | 負責 | 理由 |
|---|---|---|
| Rover.execute | 停止檢查、指令分派 | 所有車共用 |
| Rover 的 private explore | 扣 6 格、加樣本、計次一次 | 流程只寫一份，不會被每種車重抄 |
| exploreYield() | 只回答「一次得幾份」 | 唯一因車種不同的一小塊，開放給子類別覆寫 |
| HeavyRover.execute | 只多接指令 4，其餘交回 super | 不重抄 switch，父類別規則改了子類別自動跟上 |

## F3 課後遷移的決定

選路線 A：SurveyRover（精細採樣車），探索成本仍是 6，產量 1。只覆寫 `exploreYield()` 回 1，不重寫 execute、不重複宣告狀態；測試入口用 Rover 參考交給 Mission。程式在 `transfer/`。
