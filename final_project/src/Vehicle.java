// 停車場計費系統 SDD 專題
// 對應規格：spec.md 規則 R1、R2；AC-2.1、AC-2.2、AC-2.5

// 類別：Vehicle（車輛的共同父類別，抽象類別）
// 意義：進停車場的每一台車都有車牌；汽車、機車、電動車的每小時費率不同。
// 作用：車牌與「費用 = 時數 × 每小時費率」的算法寫在這裡一次；
//       種類名稱與每小時費率宣告成抽象方法，交給子類別各自決定。
//       ParkingLot 只認得 Vehicle，不必知道是哪一種車，這就是多型。
public abstract class Vehicle {
    // plate：車牌，例如 "ABC-1234"。建立後不會改變。
    private final String plate;

    // 建構子：建立一台車，記下車牌。
    public Vehicle(String plate) {
        this.plate = plate;
    }

    // getPlate：回傳車牌。ParkingLot 用它判斷是不是同一台車。
    public String getPlate() {
        return plate;
    }

    // getTypeName：回傳車種名稱，例如「汽車」。每個子類別回傳自己的名稱。
    public abstract String getTypeName();

    // getHourlyRate：回傳每小時費率（元）。規則 R1：汽車 40、機車 10、電動車 30。
    public abstract int getHourlyRate();

    // calculateFee：依停車時數算出原價。所有車種算法相同，所以寫在父類別；
    //   每小時費率由 getHourlyRate() 決定，執行時會呼叫實際物件覆寫的版本。
    //   例：汽車停 3 小時 → 3 × 40 = 120 元。
    public int calculateFee(int hours) {
        return hours * getHourlyRate();
    }

    // getLabel：顯示用文字，例如「ABC-1234 汽車」。訊息與列表都用這個格式。
    public String getLabel() {
        return plate + " " + getTypeName();
    }
}
