# 第六週 AI 使用紀錄（115_11_13）

姓名：陳俊彰　學號：A114222002

| 欄位 | 本人紀錄 |
|---|---|
| 使用工具／方式 | 真實 AI：Claude。E2 判讀的對象是教師模擬 AI 類別圖（教師自編的錯誤建議，不是真實 AI 回覆）。 |
| 目的與提問摘要 | 請 Claude 依第六週投影片與 starter 完成 Mission TODO 1–3；我沒有拿到 examples 原始檔，請它依投影片規格重寫 Battery、Lamp、Charger、RelationDemo、SampleCase、SampleCaseDemo；協助整理 SampleCase 人工初版（private capacity／count、boolean store、getFreeSpace、unload、容量修正 1..8）、E2 問題表、三份 PlantUML 與報告。 |
| 建議與本人處理 | 採納：run 先檢查 isStopped、execute 之後才建立快照、指令 0 先記再停；lowestEnergy 起點用第一筆、空清單回 -1。SampleCase 保留人工初版，拒絕模擬 AI 的 public 欄位、void store、直接累加，補回 unload、getFreeSpace、getCapacity 與容量修正，並在同一份 samplecase_initial.puml 加上審查 note 後重新產圖。重寫的 examples 以投影片上的預期輸出逐行對照，一致才採用。 |
| 本人實際驗證 | 本人電腦執行 verify_week06.ps1：RoverDemo、RelationDemo、SampleCaseDemo 與六條路線輸出都和投影片一致。D3 反例：拿掉停止檢查後 {1,1,1,1} 多出「任務已停止」，恢復後消失。E3 反例：錯誤版 超量存放=true、存量=4；修正後 超量存放=false、存量=2，剛好裝滿=3、卸載=3、空盒卸載=0；恢復後重跑 {1,1,2}、{3,9,0} 正常。三份 .puml 由本人產生 SVG 並打開檢查。細節見 LAB_REPORT 的 D3、E3。 |

## 我的反思

**哪一句需求幫我判斷 AI 建議：**「拒絕不改存量，呼叫端要知道成敗」。有這句，就能直接看出 `store(...) : void` 不行（`boolean ok = box.store(2);` 編譯不過），也能看出「直接累加、不檢查」會讓容量 3 的盒子存到 4。

**只看類別圖還不能證明什麼：**類別圖只能證明可見性、型態、能不能呼叫，不能證明方法裡的邏輯是對的。例如 store 回傳 boolean，圖上看起來正確，但條件少了超量檢查一樣會出錯，要靠 E3 實際跑反例才確認。同樣地，SVG 能顯示也只代表語法正確，不代表設計符合需求。
