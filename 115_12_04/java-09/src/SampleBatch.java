// 類別：SampleBatch（課後作業：兩批樣本）
// 意義：地面站收到的兩批樣本，每批 0 至 100 份；建立後數量不變。
// 作用：實作既有的 SampleSource 介面，讓報表讀到兩批合計，不需新增或修改 SampleReport。
// 使用約定：建構時兩批都傳入 0 至 100 的整數。
public class SampleBatch implements SampleSource {
    // firstCount：第一批的份數。
    private final int firstCount;
    // secondCount：第二批的份數。
    private final int secondCount;

    // 建構子：記住兩批的份數。
    public SampleBatch(int firstCount, int secondCount) {
        this.firstCount = firstCount;
        this.secondCount = secondCount;
    }

    // getSamples：回傳兩批合計；只讀取欄位，不改變狀態，所以每次讀到同一個數字。
    @Override
    public int getSamples() {
        return firstCount + secondCount;
    }
}
