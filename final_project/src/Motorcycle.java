// 停車場計費系統 SDD 專題
// 對應規格：規則 R1（機車每小時 10 元）；AC-2.2

// 類別：Motorcycle（機車，Vehicle 的子類別）
// 作用：只回答兩個問題：車種叫什麼、每小時多少錢。車牌與費用算法都繼承自 Vehicle。
public class Motorcycle extends Vehicle {
    // 建構子：把車牌交給父類別 Vehicle 保存。
    public Motorcycle(String plate) {
        super(plate);
    }

    // getTypeName：車種名稱固定是「機車」。
    @Override
    public String getTypeName() {
        return "機車";
    }

    // getHourlyRate：規則 R1 規定機車每小時 10 元。
    @Override
    public int getHourlyRate() {
        return 10;
    }
}
