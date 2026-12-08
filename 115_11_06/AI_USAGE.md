# 第五週 AI 使用紀錄

| 欄位 | 本人紀錄 |
|---|---|
| 使用工具／方式 | 真實 AI：Claude（Anthropic），2026/12/08；F3 使用教師模擬建議（選項 2），未另外向 AI 提問該錯誤 |
| 目的與提問摘要 | 提供第五週投影片、starter `MissionStep.java`／`MissionLog.java` 與六個範例，請 AI 協助完成 TODO 1–6、說明類別／建構子／this／private／static／參考與快照，並協助整理 LAB_REPORT 與本紀錄（含 F1 設計卡、F2 偏差表與 Prompt） |
| 建議與本人處理 | 採納：MissionStep 用 this 保存三欄、getter 只回傳、`isSuccessful()` 用 `"成功".equals(result)`；MissionLog 在 switch 之後 `history.add(new MissionStep(command, energy, result))`，回放用 `get(i)` 再讀 getter，摘要用 `isSuccessful()` 與 `"返回".equals(...)` 計數。理由：每步一個物件就不會錯位，行動後建立才是正確快照。拒絕 F3 模擬建議「固定代碼用 == 就好」，因為 == 比參考，內容相同、物件不同時會判錯，維持 equals |
| 本人實際驗證 | E1 兩物件檢查得 `1/14/成功/true`、`2/12/能源不足/false`；錯誤副本改成 `==` 後第一筆變 `false`，恢復 equals 後回到 `true`。六條路線與五筆固定狀態皆符合預期，{1,1,2} 得 6/5/3 任務成功、{3,9,0} 得 20/0/0 已返回；完整輸出見 LAB_REPORT E3 與 F3 |
