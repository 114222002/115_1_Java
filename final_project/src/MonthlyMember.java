// 停車場計費系統 SDD 專題
// 對應規格：規則 R3（月租會員免費）；AC-2.3

// 類別：MonthlyMember（月租會員，實作 Parker 介面）
// 作用：已經付過月租，出場時不再收費。
public class MonthlyMember implements Parker {
    // memberId：會員編號，例如 "M001"。
    private final String memberId;

    // 建構子：建立一位月租會員，記下會員編號。
    public MonthlyMember(String memberId) {
        this.memberId = memberId;
    }

    // getMemberId：回傳會員編號。
    public String getMemberId() {
        return memberId;
    }

    // getTypeName：身分名稱固定是「月租會員」。
    @Override
    public String getTypeName() {
        return "月租會員";
    }

    // applyDiscount：規則 R3 規定月租會員停車不另外收費，一律回傳 0。
    @Override
    public int applyDiscount(int fee) {
        return 0;
    }
}
