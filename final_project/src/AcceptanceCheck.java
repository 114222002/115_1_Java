// 停車場計費系統 SDD 專題
// 對應規格：spec.md 的全部驗收條件（AC）。每個 acXX 方法對應一條 AC。

import java.util.ArrayList;

// 類別：AcceptanceCheck（驗收檢查程式）
// 作用：把 spec.md 的每一條 AC 寫成一段檢查，執行後逐條印出 PASS 或 FAIL，最後印出通過幾條。
//       只用 if 與 boolean，不需要任何測試工具。每條 AC 都建立全新的停車場，互不影響。
public class AcceptanceCheck {
    // passed、total：目前通過幾條、總共檢查幾條。
    private static int passed = 0;
    private static int total = 0;

    // main：依規格順序執行每一條 AC 的檢查，最後印出總結。
    public static void main(String[] args) {
        System.out.println("=== 停車場計費系統 驗收檢查（spec v1.0）===");
        ac11();
        ac12();
        ac13();
        ac14();
        ac21();
        ac22();
        ac23();
        ac24();
        ac25();
        ac31();
        ac32();
        ac33();
        System.out.println("=== 通過 " + passed + " / " + total + " 條 ===");
    }

    // check：condition 為 true 印 PASS，否則印 FAIL。
    private static void check(String acId, String description, boolean condition) {
        total++;
        if (condition) {
            passed++;
            System.out.println("PASS " + acId + " " + description);
        } else {
            System.out.println("FAIL " + acId + " " + description);
        }
    }

    // newLot：建立驗收用的停車場：3 個車位（規則 R4），場內沒有車。
    private static ParkingLot newLot() {
        return new ParkingLot(3);
    }

    // ===== US-1 進場（負責人：陳俊彰）=====

    // AC-1.1：場內沒有車，第 9 時汽車 ABC-1234 臨停進場 → 成功，車位剩 2 個。
    private static void ac11() {
        ParkingLot lot = newLot();
        ParkResult result = lot.enter(new Car("ABC-1234"), new Visitor(), 9);
        check("AC-1.1", "汽車臨停進場成功、車位剩2個",
                result.isSuccess()
                        && result.getMessage().equals("成功：ABC-1234 汽車 進場，第9時，車位剩 2 個")
                        && lot.isParked("ABC-1234"));
    }

    // AC-1.2：ABC-1234 已在場內，同一車牌再進場 → 拒絕，場內車數仍 1。
    private static void ac12() {
        ParkingLot lot = newLot();
        lot.enter(new Car("ABC-1234"), new Visitor(), 9);
        ParkResult result = lot.enter(new Car("ABC-1234"), new Visitor(), 10);
        check("AC-1.2", "同車牌重複進場被拒絕、車數不變",
                !result.isSuccess()
                        && result.getMessage().equals("拒絕：ABC-1234 已在場內")
                        && lot.getParkedCount() == 1);
    }

    // AC-1.3：場內已停 3 台（車位滿），第 4 台進場 → 拒絕「車位已滿」，車數仍 3。
    private static void ac13() {
        ParkingLot lot = newLot();
        lot.enter(new Car("ABC-1234"), new Visitor(), 9);
        lot.enter(new Motorcycle("MOT-001"), new Visitor(), 9);
        lot.enter(new ElectricCar("EV-0001"), new Visitor(), 10);
        ParkResult result = lot.enter(new Car("CAR-5678"), new Visitor(), 11);
        check("AC-1.3", "車位已滿時拒絕、車數仍為3",
                !result.isSuccess()
                        && result.getMessage().equals("拒絕：車位已滿")
                        && lot.getParkedCount() == 3);
    }

    // AC-1.4：車位已滿、而且 ABC-1234 已在場內，ABC-1234 再進場
    //         → 依規則 R5 的檢查順序，回報「已在場內」，不是「車位已滿」。
    private static void ac14() {
        ParkingLot lot = newLot();
        lot.enter(new Car("ABC-1234"), new Visitor(), 9);
        lot.enter(new Motorcycle("MOT-001"), new Visitor(), 9);
        lot.enter(new ElectricCar("EV-0001"), new Visitor(), 10);
        ParkResult result = lot.enter(new Car("ABC-1234"), new Visitor(), 11);
        check("AC-1.4", "同時違反兩條規則時，依檢查順序回報「已在場內」",
                result.getMessage().equals("拒絕：ABC-1234 已在場內"));
    }

    // ===== US-2 出場繳費（負責人：陳俊憲）=====

    // AC-2.1：汽車臨停第 9 時進場、第 12 時出場 → 停 3 小時，3 × 40 = 120 元，車位釋出。
    private static void ac21() {
        ParkingLot lot = newLot();
        lot.enter(new Car("ABC-1234"), new Visitor(), 9);
        ParkResult result = lot.exit("ABC-1234", 12);
        check("AC-2.1", "汽車臨停3小時120元、車位釋出",
                result.isSuccess()
                        && result.getFee() == 120
                        && result.getMessage().equals("成功：ABC-1234 出場，停 3 小時，費用 120 元")
                        && !lot.isParked("ABC-1234")
                        && lot.getFreeSpaces() == 3);
    }

    // AC-2.2：機車臨停第 9 時進、第 9 時出 → 未滿 1 小時以 1 小時計，10 元。
    private static void ac22() {
        ParkingLot lot = newLot();
        lot.enter(new Motorcycle("MOT-001"), new Visitor(), 9);
        ParkResult result = lot.exit("MOT-001", 9);
        check("AC-2.2", "未滿1小時以1小時計：機車10元",
                result.isSuccess()
                        && result.getFee() == 10
                        && result.getMessage().equals("成功：MOT-001 出場，停 1 小時，費用 10 元"));
    }

    // AC-2.3：月租會員的汽車第 9 時進、第 15 時出 → 停 6 小時，費用 0 元。
    private static void ac23() {
        ParkingLot lot = newLot();
        lot.enter(new Car("VIP-0001"), new MonthlyMember("M001"), 9);
        ParkResult result = lot.exit("VIP-0001", 15);
        check("AC-2.3", "月租會員停6小時費用0元",
                result.isSuccess()
                        && result.getFee() == 0
                        && result.getMessage().equals("成功：VIP-0001 出場，停 6 小時，費用 0 元"));
    }

    // AC-2.4：場內沒有 XYZ-999，出場 → 拒絕「查無車輛」，車數不變。
    private static void ac24() {
        ParkingLot lot = newLot();
        lot.enter(new Car("ABC-1234"), new Visitor(), 9);
        ParkResult result = lot.exit("XYZ-999", 12);
        check("AC-2.4", "車牌不在場內時拒絕、車數不變",
                !result.isSuccess()
                        && result.getMessage().equals("拒絕：查無車輛 XYZ-999")
                        && lot.getParkedCount() == 1);
    }

    // AC-2.5：電動車臨停第 10 時進、第 12 時出 → 停 2 小時，2 × 30 = 60 元。
    private static void ac25() {
        ParkingLot lot = newLot();
        lot.enter(new ElectricCar("EV-0001"), new Visitor(), 10);
        ParkResult result = lot.exit("EV-0001", 12);
        check("AC-2.5", "電動車臨停2小時60元", result.isSuccess() && result.getFee() == 60);
    }

    // ===== US-3 查詢（負責人：陳禹寰）=====

    // AC-3.1：汽車第 9 時臨停進場、機車第 10 時月租進場 → 查詢全部，依進場先後兩行。
    private static void ac31() {
        ParkingLot lot = newLot();
        lot.enter(new Car("ABC-1234"), new Visitor(), 9);
        lot.enter(new Motorcycle("MOT-001"), new MonthlyMember("M002"), 10);
        ArrayList<String> lines = lot.carLines();
        check("AC-3.1", "全部列表兩行、依進場先後、格式正確",
                lines.size() == 2
                        && lines.get(0).equals("ABC-1234 汽車｜臨停｜第9時進場")
                        && lines.get(1).equals("MOT-001 機車｜月租會員｜第10時進場"));
    }

    // AC-3.2：場內有汽車、機車、汽車各一台 → 查詢「汽車」，只列 2 台汽車。
    private static void ac32() {
        ParkingLot lot = newLot();
        lot.enter(new Car("ABC-1234"), new Visitor(), 9);
        lot.enter(new Motorcycle("MOT-001"), new Visitor(), 10);
        lot.enter(new Car("CAR-5678"), new Visitor(), 11);
        ArrayList<String> lines = lot.carLines("汽車");
        check("AC-3.2", "依車種查詢只列出該車種的2台",
                lines.size() == 2
                        && lines.get(0).startsWith("ABC-1234 ")
                        && lines.get(1).startsWith("CAR-5678 "));
    }

    // AC-3.3：場內沒有任何車 → 查詢全部與查詢某車種都得到空清單。
    //         也就是 printCars 印「目前場內沒有車輛」、printCars("機車") 印「目前場內沒有機車」。
    private static void ac33() {
        ParkingLot lot = newLot();
        check("AC-3.3", "場內沒有車時兩種查詢都是空的",
                lot.carLines().isEmpty() && lot.carLines("機車").isEmpty());
    }
}
