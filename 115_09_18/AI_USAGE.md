# AI 使用紀錄：115_09_18

| 欄位 | 內容 |
|---|---|
| 工具、日期、使用目的 | Claude（Anthropic），2026/12/06；請 AI 協助理解第一週講義、檢查 `buildGreeting` 移植，並提供概念題的說明方向 |
| 主要 Prompt 摘要 | 提供講義、`HelloCourse.java`、`GreetingApp.java` 起始碼與 `.gitignore`；說明需求：回傳 `"Hello, " + 姓名 + "!"`、方法內不輸出、保留姓名空白、不加輸入驗證，以 Ada、Grace、Ada Lovelace 三筆檢查 |
| AI 回覆摘要 | 指出 C# `string` 在 Java 要寫 `String`、方法名稱大小寫須一致；建議只把 TODO 改為 `return "Hello, " + name + "!";`；說明 F2 範例在方法內輸出、回傳空字串，不符合需求 |
| 採用／未採用原因 | 待填（例如：採用，因為只改一行、方法內沒有輸出、符合 B1 每一項需求） |
| 人工驗證方式與結果 | 待填：自己執行 `javac -encoding UTF-8 -d out src/HelloCourse.java src/GreetingApp.java` 與 `java -cp out GreetingApp`，預期 `Hello, Ada!`、`Hello, Grace!`、`Hello, Ada Lovelace!`，實際輸出：＿＿，是否一致：＿＿ |
| 最終修改與反思 | 待填（改了哪裡、學到什麼、仍有什麼疑問） |
