// 類別：SampleBatchDemo（課後作業的執行入口）
// 作用：用既有的 SampleReport.print 顯示兩批樣本的合計，並檢查邊界與重讀一致性。
public class SampleBatchDemo {
    public static void main(String[] args) {
        // 主要案例：兩批 13 與 29 份，預期合計 42。
        // 漏算第一批會印 29，漏算第二批會印 13，三個數字都不同，所以能分辨。
        SampleBatch mixed = new SampleBatch(13, 29);
        SampleReport.print("混合樣本", mixed);
        // 邊界：兩批都是 0。
        SampleReport.print("空批次", new SampleBatch(0, 0));
        // 邊界：兩批都是上限 100。
        SampleReport.print("滿載批次", new SampleBatch(100, 100));
        // 一致性：同一物件再讀一次，結果不變。
        SampleReport.print("再次讀取", mixed);
        // 原本的來源仍用同一個報表入口，結果不變。
        Rover heavy = new HeavyRover(20, 0);
        new Mission(heavy).run(new int[] {1, 1, 2});
        SampleReport.print("重型探測車", heavy);
        SampleReport.print("樣本盒", new SampleTray(4));
    }
}
