// 作業 E：SampleCase（樣本盒）
// 需求：容量建構時決定並修正到 1..8，新盒為空；只接受正數且放得下的整批樣本，
//       拒絕不改存量並回傳 false；可查容量、存量、剩餘空間；unload 一次卸空並回傳份數。
//       外部不能任意改寫存量（欄位 private、不提供 setter）。
public class SampleCase {
    private int capacity;
    private int count;

    public SampleCase(int capacity) {
        if (capacity < 1) {
            capacity = 1;
        }
        if (capacity > 8) {
            capacity = 8;
        }
        this.capacity = capacity;
        count = 0;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getCount() {
        return count;
    }

    public int getFreeSpace() {
        return capacity - count;
    }

    // store：非正數或放不下就拒絕，存量不變。
    public boolean store(int amount) {
        if (amount <= 0 || amount > getFreeSpace()) {
            return false;
        }
        count += amount;
        return true;
    }

    // unload：卸空並回傳卸下份數；空盒回傳 0。
    public int unload() {
        int removed = count;
        count = 0;
        return removed;
    }
}
