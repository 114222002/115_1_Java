// 停車場計費系統 SDD 專題
// 對應規格：規則 R2（停車時數算法）；AC-2.1、AC-2.2

// 類別：ParkingRecord（一筆停車紀錄）
// 意義：「哪台車、什麼身分、第幾時進場」合起來就是一筆停車紀錄。
// 作用：進場成功時由 ParkingLot 建立，放進場內清單；出場時從清單移除。
public class ParkingRecord {
    // vehicle：停進來的車。型態是 Vehicle，所以汽車、機車、電動車都能放進來。
    private final Vehicle vehicle;
    // parker：這台車的身分。型態是 Parker 介面，所以臨停、月租會員都能放進來。
    private final Parker parker;
    // entryHour：進場是第幾時（0～23 的整點）。
    private final int entryHour;

    // 建構子：建立一筆停車紀錄。
    public ParkingRecord(Vehicle vehicle, Parker parker, int entryHour) {
        this.vehicle = vehicle;
        this.parker = parker;
        this.entryHour = entryHour;
    }

    // getVehicle：回傳停進來的車。
    public Vehicle getVehicle() {
        return vehicle;
    }

    // getParker：回傳這台車的身分。
    public Parker getParker() {
        return parker;
    }

    // getEntryHour：回傳進場時間。
    public int getEntryHour() {
        return entryHour;
    }

    // hoursUntil：如果在 exitHour 出場，要算幾小時。
    // 規則 R2：時數 = 出場時 − 進場時；未滿 1 小時以 1 小時計。
    // 例：第 9 時進、第 12 時出 → 3 小時；第 9 時進、第 9 時出 → 0，但最少算 1 小時。
    public int hoursUntil(int exitHour) {
        int hours = exitHour - entryHour;
        if (hours < 1) {
            return 1;
        }
        return hours;
    }
}
