// 停車場計費系統 SDD 專題
// 對應規格：規則 R1（汽車每小時 40 元）；AC-2.1

// 類別：Car（汽車，Vehicle 的子類別）
// 作用：只回答兩個問題：車種叫什麼、每小時多少錢。車牌與費用算法都繼承自 Vehicle。
public class Car extends Vehicle {
    // 建構子：把車牌交給父類別 Vehicle 保存。
    public Car(String plate) {
        super(plate);
    }

    // getTypeName：車種名稱固定是「汽車」。
    @Override
    public String getTypeName() {
        return "汽車";
    }

    // getHourlyRate：規則 R1 規定汽車每小時 40 元。
    @Override
    public int getHourlyRate() {
        return 40;
    }
}
