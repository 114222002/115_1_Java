# 第六週設計說明（DESIGN.md）

姓名：陳俊彰　學號：A114222002

## 1. 練習圖：MissionStep（B2–B3）

![MissionStep 部分成員圖](diagrams/practice.svg)

依 Java 補上 `+ getEnergy() : int` 與 `+ isSuccessful() : boolean`：兩個都是 public 實例方法、沒有參數，所以用 `+`、括號內空白、回傳型態寫在最後，不畫 static 底線。這是部分成員圖，刻意省略 getCommand、getResult，已在 note 標明。

## 2. 四個類別的責任表（D1）

| 類別 | 保存什麼 | 負責什麼 | 不負責什麼 |
|---|---|---|---|
| MissionStep | command、energy、result | 一步行動後的只讀資料、isSuccessful | 推進任務、輸出 |
| Rover | 目前 energy、samples、actionCount | 探索／掃描／充電規則；成功或耗盡後 execute 回「任務已停止」且不改狀態 | 讀腳本、記錄歷史、記住是否已返回、印報表 |
| Mission | rover、history、returned | 逐筆執行腳本；每步用行動後能源建立 MissionStep；指令 0 先記再停；Rover 停止後不再讀不再記；countOk、lowestEnergy 等摘要 | 行動扣電規則、報表格式 |
| MissionLog | 沒有物件欄位 | 固定腳本、建立 Rover 與 Mission、呼叫 run、格式化輸出 | 行動規則、停止判斷、保存歷史 |

輸出格式改成別的 Java 介面時，只要換掉 MissionLog；Rover、Mission、MissionStep 都可以不動。

## 3. 任務關係圖（D3）

![任務關係圖](diagrams/task_template.svg)

| 從 → 到 | 關係 | 多重性 | 程式證據 |
|---|---|---|---|
| Mission → Rover | 關聯（實線） | 1 | 欄位 `private Rover rover;`，建構子傳入 |
| Mission → MissionStep | 關聯（實線） | 0..* | 欄位 `private ArrayList<MissionStep> history;`；空腳本或第一步前就停止時可為 0 |
| MissionLog → Rover | 相依（虛線） | — | runMission 的區域變數 `Rover rover = new Rover(...)` |
| MissionLog → Mission | 相依（虛線） | — | runMission 的區域變數 `Mission mission`，以及 printReplay、printSummary 的參數 |
| MissionLog → MissionStep | 相依（虛線） | — | printReplay 的區域變數 `MissionStep step = mission.getStep(i)` |

多重性寫的是模型「允許」幾個，不是預設腳本這次剛好 3 筆，所以 history 那端寫 `0..*`，不寫 3。

## 4. SampleCase 設計（E1–E2）

![SampleCase 類別圖](diagrams/samplecase_initial.svg)

### 人工初版（看模擬 AI 圖之前完成並 commit）

- 欄位：`- capacity : int`、`- count : int`，都 private，不提供 setter。
- 建構子 `+ SampleCase(capacity : int)`：容量小於 1 改成 1、大於 8 改成 8；count 從 0 開始。
- `+ store(amount : int) : boolean`：`amount <= 0` 或 `amount > getFreeSpace()` 時回傳 false，存量不變；否則加上並回傳 true。
- 查詢：`+ getCapacity() : int`、`+ getCount() : int`、`+ getFreeSpace() : int`。
- `+ unload() : int`：回傳卸下份數並歸零，空盒回傳 0。
- 預測：容量 3，存 2 成功（存量 2），再存 2 失敗（存量仍 2）。

### E2：模擬 AI 類別圖的問題

| 問題 | 違反哪句需求 | 從哪個呼叫／情境看得出來 |
|---|---|---|
| `store(...) : void` | 呼叫端要知道成敗 | `boolean ok = box.store(2);` 無法編譯 |
| `+ count`、`+ capacity` 是 public | 外部不能任意改寫存量 | `box.count = 99;` 可以直接編譯，存量超過容量 |
| note 寫「直接累加、不檢查」 | 只接受正數且放得下；拒絕不改存量 | 容量 3：存 2 再存 2 → 存量變 4（E3 已重現） |
| 缺 `unload` | 一次卸空並回傳份數 | `int n = box.unload();` 無法編譯 |
| 缺剩餘空間／容量查詢 | 能查容量、存量與剩餘空間 | `box.getFreeSpace()` 無法編譯 |
| 建構子沒有容量修正 | 容量修正到 1..8 | `new SampleCase(20)` 容量變成 20 |

### 採納與拒絕

- 採納：用 capacity、count 兩個整數欄位表示狀態（和我的初版相同）。
- 拒絕：public 欄位、void store、直接累加。保留我初版的 private 欄位、boolean store 與超量檢查。
- 補回：unload、getFreeSpace、getCapacity 與容量修正。
- 改圖：在同一份 `samplecase_initial.puml` 加上 E2 審查的 note，再重新產生 SVG。

只看類別圖可以判斷「能不能呼叫、型態對不對」，但不能證明方法裡面的邏輯正確。超量檢查要靠 E3 實際執行反例才能確認。
