// 停車場計費系統 SDD 專題
// 對應規格：spec.md 第 4 節「訊息格式」；每條 AC 都用它判斷成功或拒絕

// 類別：ParkResult（一次進場或出場的結果）
// 作用：把「成功與否、要顯示的訊息、費用」包成一個物件回傳，
//       呼叫端可以直接檢查 isSuccess() 與 getFee()，不必比對訊息文字。
public class ParkResult {
    // success：true 代表成功，false 代表被拒絕。被拒絕時系統資料完全不變。
    private final boolean success;
    // message：要顯示給管理員看的一行訊息，例如「拒絕：車位已滿」。
    private final String message;
    // fee：這次要收的費用。只有出場時可能大於 0。
    private final int fee;

    // 建構子：一次給齊三項資料。
    public ParkResult(boolean success, String message, int fee) {
        this.success = success;
        this.message = message;
        this.fee = fee;
    }

    // isSuccess：回傳動作是否成功。
    public boolean isSuccess() {
        return success;
    }

    // getMessage：回傳要顯示的訊息。
    public String getMessage() {
        return message;
    }

    // getFee：回傳費用。
    public int getFee() {
        return fee;
    }
}
