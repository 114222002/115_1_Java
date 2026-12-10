// 課後作業 路線 A 的測試入口：用 Rover 參考接收 SurveyRover，交給同一份 Mission。
public class SurveyRoverTry {
    public static void main(String[] args) {
        missionCase("20/0 {1,1,2}", new SurveyRover(20, 0), new int[] {1, 1, 2}, "6/3/3/任務未完成/3");
        missionCase("6/4 {1,3}", new SurveyRover(6, 4), new int[] {1, 3}, "0/5/1/任務成功/1");
        Rover low = new SurveyRover(5, 0);
        check("5/0 execute(1)", low.execute(1) + "/" + state(low), "能源不足/5/0/0");
        Rover done = new SurveyRover(20, 5);
        check("20/5 execute(1)", done.execute(1) + "/" + state(done), "任務已停止/20/5/0");
        // 本人反例：20/3 {1,1}。採樣車 3+1=4、4+1=5，第 2 步才達標 → 8/5/2，2 步。
        // 若產量方法沒有真正覆寫（或父類別仍寫死 2），第 1 步就 5 份停止 → 14/5/1，1 步，會顯示不符。
        missionCase("反例 20/3 {1,1}", new SurveyRover(20, 3), new int[] {1, 1}, "8/5/2/任務成功/2");
        // 與一般車比較：同一份腳本、同樣初始狀態
        missionCase("比較 一般車 20/0 {1,1,2}", new Rover(20, 0), new int[] {1, 1, 2}, "6/5/3/任務成功/3");
        missionCase("比較 一般車 20/3 {1,1}", new Rover(20, 3), new int[] {1, 1}, "14/5/1/任務成功/1");
    }

    static String state(Rover r) {
        return r.getEnergy() + "/" + r.getSamples() + "/" + r.getActionCount();
    }

    static void missionCase(String label, Rover rover, int[] script, String expected) {
        Mission mission = new Mission(rover);
        mission.run(script);
        check(label, state(rover) + "/" + mission.getOutcome() + "/" + mission.getStepCount(), expected);
    }

    static void check(String label, String actual, String expected) {
        String mark = actual.equals(expected) ? "相符" : "不符";
        System.out.println(label + ": " + actual + " （預期 " + expected + "） " + mark);
    }
}
