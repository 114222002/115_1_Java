# 第八週 AI 使用與驗證紀錄（115_11_27）

學生姓名／學號：陳俊彰／A114222002

| 使用目的與來源 | Prompt／建議摘要 | 採納或拒絕及理由 | 人工驗證方式與結果 | 最終修改 |
|---|---|---|---|---|
| 課堂 Code Review，**教師設計的模擬 AI**（ai/HeavyRover.java，不是真實 AI 對話） | 需求：讓重型車探索得 3 份，成本與停止規則不變。模擬 AI 建議在子類別新增同名 private explore，宣稱 execute 會自動使用它 | **拒絕**。Rover.execute 呼叫的是 Rover 自己的 private explore；private 方法不能被覆寫，子類別同名方法是另一個方法，永遠不會被呼叫 | 先預測「能編譯，但探索仍得 2 份」。在 ai-check 執行 HeavyRoverTry：「探索後」與「完成後狀態維持」顯示 6/5/2/1，預期 6/6/2/1，不符；其他 13 行相符。在 AI 方法前加 @Override 編譯失敗（method does not override...）。修正後同一個 HeavyRoverTry 15 行全部相符。細節見 LAB_REPORT E2–E4 | 刪除子類別的 private explore，改為 `@Override protected int exploreYield()` 回 3；drill、execute、Rover 都不改 |
| **真實 AI：Claude**（2026-12-10） | 依第八週投影片與 starter 協助完成 TODO 1–4、CompareMissions、D5 測試入口、課後作業 SurveyRover、F1 類別圖與報告整理 | **採納**：explore 改呼叫 exploreYield()、HeavyRover 覆寫 exploreYield 與 execute（用 super.execute 交回其他指令）、兩車都用 Rover 參考交給各自的 Mission。採納理由是 HeavyRoverTry、DrillMissionTry 的預期值是老師訂的規格，跑完全部相符才採用 | 本人電腦執行 verify_week08.ps1：五個入口、ai-check 修正前後、B2/C2/E3 編譯錯誤實驗、D5 反例（含故意做錯的兩種副本）、SurveyRoverTry 全部和預期一致；dispatch_practice.puml 由本人產生 SVG 並打開核對 | 正式 src 的 Rover、HeavyRover、CompareMissions；experiments、transfer、diagrams |

本人 E1 預測：能編譯；鑽探後再 execute(1)，samples 是 3 + 2 = 5，不是 6；execute 會走 Rover 自己的 private explore，子類別的 explore 不會被用到。

修正前 commit／證據：`[AI] 模擬AI原文`（commit 碼見 LAB_REPORT G 節）；HeavyRoverTry 兩行不符，輸出貼在 LAB_REPORT E2。

修正後 commit／相同案例重測：`[fix] 刪除private explore改覆寫exploreYield`（commit 碼見 LAB_REPORT G 節）；同一個 HeavyRoverTry 15 行全部相符，輸出貼在 LAB_REPORT E4。

三至五句補強 Prompt：請只在 HeavyRover 新增 `@Override protected int exploreYield()`，固定回傳 3，名稱、無參數與 int 回傳型態都必須和 Rover 相同。這個方法只能回傳數字，不可以扣能源、加樣本或呼叫 countAction()，也不要新增 private explore 或改寫 execute 的探索流程。不要修改 Rover 與 Mission。預期 HeavyRover(20,0) 跑 {1,1,2} 得 8/6/2、任務成功、2 步；HeavyRover(6,2) 跑 {1,3} 得 0/5/1、任務成功、1 步。請區分推論與實測，不要宣稱已執行。

AI 宣稱通過不算人工驗證：以上每一項都以本人電腦實際執行的輸出為準。
