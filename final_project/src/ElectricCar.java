// 停車場計費系統 SDD 專題
// 對應規格：規則 R1（電動車每小時 30 元）；AC-2.5

// 類別：ElectricCar（電動車，Vehicle 的子類別）
// 作用：只回答兩個問題：車種叫什麼、每小時多少錢。車牌與費用算法都繼承自 Vehicle。
public class ElectricCar extends Vehicle {
    // 建構子：把車牌交給父類別 Vehicle 保存。
    public ElectricCar(String plate) {
        super(plate);
    }

    // getTypeName：車種名稱固定是「電動車」。
    @Override
    public String getTypeName() {
        return "電動車";
    }

    // getHourlyRate：規則 R1 規定電動車每小時 30 元。
    @Override
    public int getHourlyRate() {
        return 30;
    }
}
