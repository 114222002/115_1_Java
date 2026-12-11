// 類別：SampleOverloadDemo（過載比較入口）
// 意義：把同一台車經不同型態的參考、以及樣本盒與手動數量，並排交給 print 的程式入口。
// 作用：用六行輸出比較編譯器各選到哪一個 print。
public class SampleOverloadDemo {
    // main：程式進入點。先讓一台重型車跑完任務，再依序印出六行報表。
    public static void main(String[] args) {
        Rover rover = new HeavyRover(20, 0);
        // 先把任務跑完，再用報表讀取同一台車的狀態。
        Mission mission = new Mission(rover);
        mission.run(new int[] {1, 1, 2});

        // TODO 4：source 和 rover 指向同一個物件（能源 8、樣本 6 只有一份），只差宣告型態。
        SampleSource source = rover;
        SampleReport.print("重型探測車", rover);            // Rover 參考：兩版都放得進去，Rover 較具體 → 詳報
        SampleReport.print("重型探測車", source);           // SampleSource 參考：只有共用版放得進去
        SampleReport.print("樣本盒", new SampleTray(4));    // SampleTray 放不進 Rover → 共用版
        SampleReport.print("空盒", new SampleTray(0));      // 共用版，再轉交 int 版
        SampleReport.print("手動清點", 7);                  // int → 直接選 int 版
        SampleReport.print("手動清點", 0);                  // int → 直接選 int 版
    }
}
