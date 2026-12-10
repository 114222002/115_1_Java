// 類別：AnonymousSourceDemo（選做：用匿名類別提供固定樣本數）
// 作用：比較具名的 SampleTray 與「當場寫出」的匿名 SampleSource，兩者都交給同一個報表方法。
public class AnonymousSourceDemo {
    public static void main(String[] args) {
        SampleSource named = new SampleTray(3);
        // 匿名類別：沒有名字、實作了 SampleSource 的類別，只在這裡用一次。
        SampleSource fixed = new SampleSource() {
            @Override
            public int getSamples() {
                return 3;
            }
        };
        SampleReport.print("具名樣本盒", named);
        SampleReport.print("匿名固定來源", fixed);
    }
}
