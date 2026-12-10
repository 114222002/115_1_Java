// 範例：Battery（電池）——自己管理能源，扣電與充電規則都在這個類別裡。
public class Battery {
    private int energy;

    public Battery(int energy) {
        this.energy = energy;
    }

    public int getEnergy() {
        return energy;
    }

    // use：amount 大於目前能源就回傳 false、不扣；否則扣掉並回傳 true。
    public boolean use(int amount) {
        if (amount > energy) {
            return false;
        }
        energy -= amount;
        return true;
    }

    // charge：已滿（20）回傳 false；否則 +5，最多 20。
    public boolean charge() {
        if (energy == 20) {
            return false;
        }
        energy += 5;
        if (energy > 20) {
            energy = 20;
        }
        return true;
    }
}
