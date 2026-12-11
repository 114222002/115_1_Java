// 停車場計費系統 SDD 專題
// 對應規格：US-1 進場（AC-1.1～1.4）、US-2 出場繳費（AC-2.1～2.5）、US-3 查詢（AC-3.1～3.3）

import java.util.ArrayList;

// 類別：ParkingLot（停車場管理系統）
// 意義：整個停車場的管理台，記錄「總共幾個車位」與「目前場內有哪些車」。
// 作用：提供進場、出場、查詢三個功能，並負責檢查規格裡的每一條規則。
//       它只透過 Vehicle 與 Parker 兩個型態工作，所以新增車種或身分時，這個類別不必修改。
public class ParkingLot {
    // capacity：停車場總車位數，建立後不變。
    private final int capacity;
    // parked：目前在場內的停車紀錄，依進場先後排列。出場成功後該筆會被移除。
    private final ArrayList<ParkingRecord> parked = new ArrayList<>();

    // 建構子：建立一座有 capacity 個車位的停車場，一開始場內沒有車。
    public ParkingLot(int capacity) {
        this.capacity = capacity;
    }

    // indexOfPlate：用車牌找這台車在 parked 清單的位置；找不到回傳 -1。
    private int indexOfPlate(String plate) {
        for (int i = 0; i < parked.size(); i++) {
            if (parked.get(i).getVehicle().getPlate().equals(plate)) {
                return i;
            }
        }
        return -1;
    }

    // isParked：回傳這個車牌目前是否在場內。
    public boolean isParked(String plate) {
        return indexOfPlate(plate) != -1;
    }

    // getParkedCount：回傳目前場內車數。驗收用它確認「被拒絕時資料沒有改變」。
    public int getParkedCount() {
        return parked.size();
    }

    // getFreeSpaces：回傳剩餘車位數。
    public int getFreeSpaces() {
        return capacity - parked.size();
    }

    // enter：車輛進場。
    // 規則 R5 規定一次只回報一個原因，依下列順序檢查，第一個不通過就拒絕：
    //   1. 同一個車牌已在場內 → 拒絕（AC-1.2、AC-1.4）
    //   2. 車位已滿           → 拒絕（AC-1.3）
    // 全部通過才建立紀錄（AC-1.1）。被拒絕時不改變任何資料（規則 R6）。
    public ParkResult enter(Vehicle vehicle, Parker parker, int hour) {
        if (isParked(vehicle.getPlate())) {
            return new ParkResult(false, "拒絕：" + vehicle.getPlate() + " 已在場內", 0);
        }
        if (getFreeSpaces() <= 0) {
            return new ParkResult(false, "拒絕：車位已滿", 0);
        }
        parked.add(new ParkingRecord(vehicle, parker, hour));
        return new ParkResult(true, "成功：" + vehicle.getLabel() + " 進場，第" + hour
                + "時，車位剩 " + getFreeSpaces() + " 個", 0);
    }

    // exit：車輛出場並計費。
    // 步驟：找到紀錄 → 算時數（R2）→ 車種算原價（R1）→ 身分決定實付金額（R3）→ 移除紀錄、釋出車位。
    // 找不到這個車牌就拒絕（AC-2.4）。
    public ParkResult exit(String plate, int hour) {
        int index = indexOfPlate(plate);
        if (index == -1) {
            return new ParkResult(false, "拒絕：查無車輛 " + plate, 0);
        }
        ParkingRecord record = parked.get(index);
        int hours = record.hoursUntil(hour);
        int fee = record.getParker().applyDiscount(record.getVehicle().calculateFee(hours));
        parked.remove(index);
        return new ParkResult(true, "成功：" + plate + " 出場，停 " + hours + " 小時，費用 "
                + fee + " 元", fee);
    }

    // carLines（不帶參數）：把場內全部車輛轉成文字，一台一行，依進場先後（AC-3.1）。
    public ArrayList<String> carLines() {
        ArrayList<String> lines = new ArrayList<>();
        for (ParkingRecord record : parked) {
            lines.add(formatRecord(record));
        }
        return lines;
    }

    // carLines（帶車種名稱）：和上一個方法同名、參數不同，只轉出這個車種（AC-3.2）。
    // 名稱相同、參數不同，這就是第 10 週學的「過載」。
    public ArrayList<String> carLines(String typeName) {
        ArrayList<String> lines = new ArrayList<>();
        for (ParkingRecord record : parked) {
            if (record.getVehicle().getTypeName().equals(typeName)) {
                lines.add(formatRecord(record));
            }
        }
        return lines;
    }

    // printCars（不帶參數）：印出場內全部車輛；沒有車時印「目前場內沒有車輛」（AC-3.1、AC-3.3）。
    public void printCars() {
        printLines(carLines(), "目前場內沒有車輛");
    }

    // printCars（帶車種名稱）：只印這個車種；沒有時印「目前場內沒有<車種>」（AC-3.2、AC-3.3）。
    public void printCars(String typeName) {
        printLines(carLines(typeName), "目前場內沒有" + typeName);
    }

    // formatRecord：把一筆紀錄排成規格規定的一行，例如「ABC-1234 汽車｜臨停｜第9時進場」。
    private String formatRecord(ParkingRecord record) {
        return record.getVehicle().getLabel() + "｜" + record.getParker().getTypeName()
                + "｜第" + record.getEntryHour() + "時進場";
    }

    // printLines：兩個 printCars 共用的輸出步驟。清單是空的就印 emptyMessage，否則逐行印出。
    private void printLines(ArrayList<String> lines, String emptyMessage) {
        if (lines.isEmpty()) {
            System.out.println(emptyMessage);
            return;
        }
        for (String line : lines) {
            System.out.println(line);
        }
    }
}
