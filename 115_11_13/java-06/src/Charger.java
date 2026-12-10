// 範例：Charger（充電器）——只在「參數」中使用電池，不保存 → 相依。
public class Charger {
    public boolean refill(Battery battery) {
        return battery.charge();
    }
}
