// 停車場計費系統 SDD 專題
// 對應規格：規則 R3（臨停付全額）；AC-2.1

// 類別：Visitor（臨停，實作 Parker 介面）
// 作用：臨停的車照原價付費。
public class Visitor implements Parker {
    // getTypeName：身分名稱固定是「臨停」。
    @Override
    public String getTypeName() {
        return "臨停";
    }

    // applyDiscount：臨停沒有優惠，原價多少就付多少。
    @Override
    public int applyDiscount(int fee) {
        return fee;
    }
}
