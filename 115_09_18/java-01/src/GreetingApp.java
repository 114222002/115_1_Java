public class GreetingApp {
    public static void main(String[] args) {
        // 使用固定資料，讓兩套 IDE 與 clone 後的結果可以逐行比較。
        String first = buildGreeting("Ada");
        System.out.println(first);
        System.out.println(buildGreeting("Grace"));
        System.out.println(buildGreeting("Ada Lovelace"));
    }

    static String buildGreeting(String name) {
        // 依 C# BuildGreeting 的規則組字串並回傳；此方法不負責輸出。
        return "Hello, " + name + "!";
    }
}
