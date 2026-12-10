// 作業 E3：樣本盒驗收——容量 3，先存 2，再存 2（超量），再存 1（剛好裝滿），卸空兩次。
public class SampleCaseDemo {
    public static void main(String[] args) {
        SampleCase box = new SampleCase(3);
        System.out.println("第一次=" + box.store(2) + ", 存量=" + box.getCount());
        System.out.println("超量存放=" + box.store(2) + ", 存量=" + box.getCount());
        System.out.println("剛好裝滿=" + box.store(1) + ", 存量=" + box.getCount());
        System.out.println("卸載=" + box.unload());
        System.out.println("空盒卸載=" + box.unload());
    }
}
