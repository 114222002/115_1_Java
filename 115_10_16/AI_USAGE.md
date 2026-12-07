# 第三週 AI 使用紀錄

| 欄位 | 記錄 |
|---|---|
| 使用工具 | Claude（Anthropic），2026/12/07 |
| 使用目的與提問摘要 | 提供第三週講義、作業說明、starter `RoverMission.java` 與四支範例，請 AI 協助完成 D1–D3、說明 if／switch／迴圈相關概念題，並協助整理實作講義與本紀錄。AI 除錯選講義第 2 題的教師模擬建議：「移除 case 1 尾端的 break」。 |
| AI 建議與本人處理 | AI 建議 D1、D2 用 `if (energy >= 6)`／`if (energy >= 2)` 包住扣能源、加樣本與 `actionCount++`，不足時只印 NOT_ENOUGH_ENERGY；D3 用 `if (energy < 20)` 先加 5 再以 if 封頂 20，滿電印 ALREADY_FULL。我採納，因為只有成功行動才會計次，拒絕時狀態不變，符合規則。對模擬建議「移除 case 1 的 break」我拒絕：移除後 Java 會 fall-through 到 case 2，一次指令做探索加掃描；最小修正是把 break 加回去。 |
| 實際驗證結果 | 四條路線（0／1、1、2／五次 2／3、9、0）與三筆固定狀態（5／0、6／0、2／4）結果都和預期一致；移除 break 的錯誤版輸入 1、1、2 得 4／6／4，修正後恢復為 6／5／3 SUCCESS。完整數值見 `LAB_REPORT.md` D 節三張表。 |
