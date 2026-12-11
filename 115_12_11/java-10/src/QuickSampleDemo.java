// 類別：QuickSampleDemo（課後作業：樣本快速查詢入口）
// 意義：測試單參數 print(SampleSource) 的程式入口。
// 作用：用宣告為 Rover 的車輛和一個空樣本盒各呼叫一次，觀察只有一個引數時選到哪一個 print。
public class QuickSampleDemo {
    // main：程式進入點。重型車 20/0 跑 {1, 1, 2} 後查一次，再查一個 0 份的樣本盒。
    public static void main(String[] args) {
        Rover rover = new HeavyRover(20, 0);
        Mission mission = new Mission(rover);
        mission.run(new int[] {1, 1, 2});

        // 一個引數：只有 print(SampleSource) 的參數個數相同，rover 是 SampleSource，放得進去。
        SampleReport.print(rover);
        // 零樣本邊界：空樣本盒應印 0。
        SampleReport.print(new SampleTray(0));
    }
}
