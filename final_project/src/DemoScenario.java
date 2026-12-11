// 停車場計費系統 SDD 專題
// 對應規格：G2 展示用的固定劇本

// 類別：DemoScenario（展示情境）
// 作用：照時間順序執行一段固定劇本，讓觀眾看到進場、拒絕、出場計費與查詢都照規格運作。
//       劇本固定，每次輸出都一樣。
public class DemoScenario {
    public static void main(String[] args) {
        ParkingLot lot = new ParkingLot(3);
        System.out.println("=== 停車場計費系統 展示情境（3 個車位）===");
        show("第9時 汽車 ABC-1234 臨停進場", lot.enter(new Car("ABC-1234"), new Visitor(), 9));
        show("第9時 機車 MOT-001 臨停進場", lot.enter(new Motorcycle("MOT-001"), new Visitor(), 9));
        show("第10時 汽車 VIP-0001 月租進場", lot.enter(new Car("VIP-0001"), new MonthlyMember("M001"), 10));
        show("第11時 電動車 EV-0001 臨停進場", lot.enter(new ElectricCar("EV-0001"), new Visitor(), 11));
        show("第11時 汽車 ABC-1234 又要進場", lot.enter(new Car("ABC-1234"), new Visitor(), 11));

        System.out.println("--- 第11時 場內全部車輛 ---");
        lot.printCars();
        System.out.println("--- 第11時 場內汽車 ---");
        lot.printCars("汽車");

        show("第11時 機車 MOT-001 出場", lot.exit("MOT-001", 11));
        show("第12時 汽車 ABC-1234 出場", lot.exit("ABC-1234", 12));
        show("第12時 電動車 EV-0001 進場", lot.enter(new ElectricCar("EV-0001"), new Visitor(), 12));
        show("第16時 汽車 VIP-0001 出場", lot.exit("VIP-0001", 16));
        show("第16時 汽車 XYZ-999 出場", lot.exit("XYZ-999", 16));

        System.out.println("--- 第16時 場內全部車輛 ---");
        lot.printCars();
        System.out.println("--- 第16時 場內機車 ---");
        lot.printCars("機車");
    }

    // show：印出一行「動作說明 → 系統回覆的訊息」。
    private static void show(String action, ParkResult result) {
        System.out.println(action + " → " + result.getMessage());
    }
}
