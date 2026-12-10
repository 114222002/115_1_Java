// 範例：Lamp（燈具）——用「欄位」保存一顆電池 → 關聯。
public class Lamp {
    private Battery battery;

    public Lamp(Battery battery) {
        this.battery = battery;
    }

    // turnOn：開燈要耗用 amount 格能源，成敗由電池決定。
    public boolean turnOn(int amount) {
        return battery.use(amount);
    }
}
