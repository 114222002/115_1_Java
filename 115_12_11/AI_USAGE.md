# 第 10 週 AI 使用與驗證紀錄（115_12_11）

姓名／學號：陳俊彰／A114222002

| 來源與目的 | 需求或 Prompt 摘要 | 採納／拒絕及理由 | 人工驗證與最小修正 |
|---|---|---|---|
| **教師模擬 AI**（ai/SampleReport.java，不是真實 AI 對話），檢查共用報表格式 | 送出前寫的規格：同一台車以 `Rover` 參考呼叫時印樣本數與能源，以 `SampleSource` 參考呼叫時只印樣本數；樣本盒用共用格式；手動清點給整數只印數量；報表只讀，不改狀態。預測同一台車兩行應為「樣本數=6 能源=8」「樣本數=6」 | **採納**：詳報版、int 版、共用版用 `source.getSamples()` 轉交 int 版的寫法。**拒絕**：共用版裡 `instanceof Rover` 後轉型再轉交詳報的那個 if。理由：呼叫端用 SampleSource 參考時規格要共用一行，AI 版卻依實際物件改印能源，呼叫端拿不到共用格式 | 在 ai-check 副本（本人完成的 src＋模擬 AI 的 SampleReport）編譯成功。SampleOverloadDemo 第二行錯成「重型探測車 樣本數=6 能源=8」，其餘五行正確；舊入口 SampleReportDemo 第一行也多出能源 8。最小修正：只刪掉整個 if（含 return），保留 `print(label, source.getSamples());`。重編譯後用同一個 SampleOverloadDemo 重跑：第一行有能源 8，第二行只有樣本數 6，樣本盒及手動四行符合規格；SampleReportDemo 也恢復 6／4／0。細節見 LAB_REPORT D 節 |
| **真實 AI：Claude**（2026-12-11），協助完成作業 | 依第十週投影片與 starter，請 Claude 協助完成 TODO 1–4、課後作業單參數快速查詢、A3 編譯實驗、StackOverflowError 陷阱、抓寫死數字案例與報告整理 | 採納：`print(String, Rover)` 詳報、`print(String, int)` 手動清點、共用版轉交 int 版、SampleReportDemo 改用 SampleSource 參考、六行呼叫、`print(SampleSource)` 補標籤後轉交共用版。採納理由是投影片的預期輸出與回歸檢查都對得上 | 本人在學校電腦（JDK 24）執行 verify_week10.ps1：通過 16 項，失敗 0 項。SampleOverloadDemo 六行（6 能源 8／6／4／0／7／0）、SampleReportDemo 三行（6／4／0）、QuickSampleDemo 兩行（6／0）、CompareMissions 6/5/3 與 8/6/2、HeavyRoverTry 15 行都和預期相同；A3 兩個編譯錯誤、Rover 版轉交給自己的 StackOverflowError、樣本盒改 9 份的抓錯案例也都和投影片一致 |

AI 宣稱通過不算人工驗證：以上每一項都以本人電腦實際執行的輸出為準。
