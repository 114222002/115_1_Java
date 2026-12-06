# AI 使用紀錄：115_09_18

| 欄位 | 內容 |
|---|---|
| 工具、日期、使用目的 | Claude（Anthropic），2026/12/06；請 AI 協助理解第一週講義、檢查 `buildGreeting` 移植、提供概念題說明方向、排除 JDK 安裝問題，並協助整理本紀錄與實作紀錄的文字 |
| 主要 Prompt 摘要 | 提供講義、`HelloCourse.java`、`GreetingApp.java` 起始碼與 `.gitignore`；說明需求：回傳 `"Hello, " + 姓名 + "!"`、方法內不輸出、保留姓名空白、不加輸入驗證，以 Ada、Grace、Ada Lovelace 三筆檢查；另提供 PowerShell 錯誤畫面詢問 JDK 安裝失敗原因 |
| AI 回覆摘要 | 指出 C# `string` 在 Java 要寫 `String`、方法名稱大小寫須一致；建議只把 TODO 改為 `return "Hello, " + name + "!";`；說明 F2 範例在方法內輸出、回傳空字串，不符合需求；判斷安裝錯誤 1603 與「磁碟空間不足」來自 C 槽已滿，建議改用 ZIP 版 JDK 解壓縮到 D 槽並設定使用者 PATH |
| 採用／未採用原因 | 採用。修改只有 TODO 那一行，方法內沒有 `println`，結果用 `return` 交給 `main` 輸出，姓名中的空白也原樣保留，符合 B1 的每一項需求，沒有加入不需要的功能。JDK 的安裝建議也採用，因為 `Get-PSDrive` 確認 C 槽只剩 0.1 GB，D 槽空間足夠 |
| 人工驗證方式與結果 | 在 `115_09_18/java-01` 開 PowerShell，`java -version`、`javac -version` 皆顯示 21.0.13.1；執行 `javac -encoding UTF-8 -d out src/HelloCourse.java src/GreetingApp.java` 與 `java -cp out GreetingApp`，預期 `Hello, Ada!`、`Hello, Grace!`、`Hello, Ada Lovelace!`，實際輸出相同，三筆皆通過 |
| 最終修改與反思 | 修改：`GreetingApp.java` 的 `return "TODO";` 改為 `return "Hello, " + name + "!";`；`HelloCourse.java` 第一行改為 `Hello, my Java course!`。學到：C# 和 Java 很像但不能直接照搬，型態名稱（`string`／`String`）和大小寫都會造成編譯錯誤；能編譯不代表符合需求，要用多筆資料測回傳值；畫面上有印出文字也不代表方法有正確回傳。另外也學到 IDE 只是編輯器，真正編譯執行要靠 JDK，安裝失敗時要先看錯誤訊息找原因。仍有疑問：static 方法和一般方法實際上要怎麼選擇，期待後續週次學習 |
