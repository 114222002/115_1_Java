// 類別：SampleReport（樣本報表）
// 意義：地面站的報表工具，所有方法都叫 print，靠「參數不同」區分（過載）。
// 作用：呼叫時，編譯器依引數的個數與宣告型態，選出要用哪一個 print。
// 本週完成三個雙參數過載（共用、車輛詳報、手動清點），課後作業再加單參數快速查詢。
public class SampleReport {
    // print（共用報表）：印出一行「<標籤> 樣本數=<數量>」。任何實作 SampleSource 的物件都能傳入。
    // TODO 3：先讀數量，再轉交給 int 版，輸出格式只寫在 int 版一處。
    public static void print(String label, SampleSource source) {
        // 介面只提供樣本數；source.getSamples() 是 int，所以這裡選到 print(String, int)，不會選回自己。
        print(label, source.getSamples());
    }

    // TODO 1：print（車輛維運詳報）：印出一行「<標籤> 樣本數=<數量> 能源=<能源>」。
    // 只用公開 getter 讀取，不改車輛狀態，也不碰任務日誌。
    // 注意：這裡不能寫 print(label, rover)，rover 宣告為 Rover 會再選到本方法，造成 StackOverflowError。
    public static void print(String label, Rover rover) {
        System.out.println(label + " 樣本數=" + rover.getSamples() + " 能源=" + rover.getEnergy());
    }

    // TODO 3：print（手動清點）：直接給一個整數，印共用格式「<標籤> 樣本數=<數量>」。
    public static void print(String label, int samples) {
        System.out.println(label + " 樣本數=" + samples);
    }

    // 課後作業：print（單參數快速查詢）：固定標籤「快速查詢」，只做一件事：轉交共用報表。
    // 本體裡 source 宣告為 SampleSource，所以就算傳進來的是一台車，也只會選到共用版，不會印能源。
    public static void print(SampleSource source) {
        print("快速查詢", source);
    }
}
