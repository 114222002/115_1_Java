# 第四週 AI 使用紀錄

| 欄位 | 記錄 |
|---|---|
| 使用工具 | Claude（Anthropic），2026/12/07 |
| 使用目的與提問摘要 | 提供第四週講義、starter `MissionLog.java` 與範例，請 AI 協助完成 TODO 1–5、說明陣列／參考／ArrayList／Collections 概念題，並協助整理實作講義與本紀錄。F3 選第 1 種模擬建議：「刪掉 countCommands 的範圍檢查，因為指令只有 0–3」。 |
| AI 建議與本人處理 | 採納：TODO 2 每步同時把 command、energy、result 加進三條清單（拒絕、無效、返回也記）；TODO 3 用同一索引 i 讀三條清單；TODO 1 只在 `command >= 0 && command < counts.length` 時累加；TODO 4 用 `Collections.frequency` 算成功與返回，拒絕＝步數－成功－返回，略過＝腳本長度－步數；TODO 5 先用 `isEmpty` 判斷再用 `min`。拒絕模擬建議：日誌也會記無效指令（例如 9），刪掉範圍檢查會讓 `counts[9]` 越界，所以保留範圍檢查。 |
| 實際驗證結果 | 副本刪掉範圍檢查後用 {3,9,0}，回放印完三步就丟出 `ArrayIndexOutOfBoundsException: Index 9 out of bounds for length 4`；恢復檢查後得 指令次數=[1,0,0,1]、步數=3、成功=0、拒絕=2、略過=0、已返回。{1,1,2} 得 6/5/3 任務成功。六條路線與五筆固定狀態皆符合預期，完整紀錄見 `LAB_REPORT.md` E 節與 F3。 |
