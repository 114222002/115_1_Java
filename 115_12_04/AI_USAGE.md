# 第 9 週 AI 使用紀錄（115_12_04）

姓名／學號：陳俊彰／A114222002

| 來源與目的 | 人工草案與 Prompt 摘要 | 回覆摘要與採納理由 | 人工驗證與最小修正 |
|---|---|---|---|
| **課堂模擬**（教師撰寫的模擬 AI 回覆 ai/SampleReport.java，不是真實 AI 對話），核對共用報表的參數 | 人工草案：報表只需讀「目前樣本數」，提議無參數的 `int getSamples()`，讀取不改狀態；來源有 Rover 家族與 SampleTray。Prompt 寫明：呼叫者是 `SampleReport.print`，要同時處理重型車與樣本盒；必要操作 `int getSamples()`；限制是資料由來源自己保存、讀取無副作用、參數必須保留 SampleSource；驗收案例 6、4、0 三行 | 模擬回覆的輸出格式與 `source.getSamples()` 讀法可用，**採納**；但參數型態寫成 `Rover`，會把樣本盒排除在外，**拒絕**這一點 | 預測：重型車能通過，兩個樣本盒不能。ai-check 編譯得到 2 個錯誤：`incompatible types: SampleTray cannot be converted to Rover`（樣本盒、空盒兩行）。最小修正：參數 `Rover source` 改成 `SampleSource source`，其餘不動。用同一組案例重跑得到「重型探測車 樣本數=6、樣本盒 樣本數=4、空盒 樣本數=0」。細節見 LAB_REPORT E 節 |
| **真實 AI：Claude**（2026-12-10），協助完成作業 | 依第九週投影片與 starter，請 Claude 協助完成 TODO 1–4、課後作業 SampleBatch、選做匿名來源、編譯實驗與報告整理 | 採納：StandardRover 覆寫 exploreYield 回 2、Rover 改抽象並實作 SampleSource、SampleTray 回傳自己的欄位、報表參數用 SampleSource、SampleBatch 實作同一介面並回傳兩批合計。採納理由是投影片的預期輸出與回歸檢查都對得上 | 本人電腦執行 verify_week09.ps1：CompareMissions 和第八週基準逐行相同、HeavyRoverTry 15 行相符、SampleReportDemo 6/4/0、SampleBatchDemo 42/0/200/42；B4 兩個實驗與範例五個實驗的編譯錯誤都和投影片一致；故意漏算第一批、第二批分別印 29、13，證明案例抓得到 |

AI 宣稱通過不算人工驗證：以上每一項都以本人電腦實際執行的輸出為準。
