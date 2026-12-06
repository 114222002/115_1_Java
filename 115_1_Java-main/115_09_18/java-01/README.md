# java-01：HelloCourse 與 GreetingApp

第一週（115_09_18）實作：確認 Java 執行環境，並把 C# WinForms 的 `BuildGreeting` 移植成 Java 的 `buildGreeting`。

- JDK：21（請依自己電腦 `java -version` 的實際結果修改）
- 不使用 GUI、package 或外部函式庫

## 執行方式

在 `115_09_18/java-01` 目錄執行：

```powershell
javac -encoding UTF-8 -d out src/HelloCourse.java src/GreetingApp.java
java -cp out HelloCourse
java -cp out GreetingApp
```

`out` 是編譯產物，已由根目錄 `.gitignore` 排除；clone 後須重新編譯。

## 預期輸出

HelloCourse：

```text
Hello, my Java course!
Course: Object-Oriented Programming
```

GreetingApp：

```text
Hello, Ada!
Hello, Grace!
Hello, Ada Lovelace!
```
