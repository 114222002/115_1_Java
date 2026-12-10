// D5 本人測試入口：沿用正式 src 的 Rover、HeavyRover、Mission、MissionStep。
// 每個案例都用新車、新任務，用 Rover 型態參考交給 Mission，不判斷車種。
public class EdgeCaseTry {
    public static void main(String[] args) {
        // 邊界 1：6 格、2 份，腳本 {1, 3}——探索剛好用光能源
        run("邊界1 一般車 6/2 {1,3}", new Rover(6, 2), new int[] {1, 3});
        run("邊界1 重型車 6/2 {1,3}", new HeavyRover(6, 2), new int[] {1, 3});
        // 邊界 2：5 格、0 份，腳本 {1}——能源差 1 格，探索被拒
        run("邊界2 一般車 5/0 {1}", new Rover(5, 0), new int[] {1});
        run("邊界2 重型車 5/0 {1}", new HeavyRover(5, 0), new int[] {1});
        // 本人反例：20/0 跑 {1, 2, 2}
        // 重型車探索得 3，再掃描兩次 → 3+1=4、4+1=5，第 3 步才達標，步數=3、行動次數=3。
        // 能抓到：(a) TODO 1 漏做（產量仍 2 → 2+1+1=4，任務未完成）；
        //        (b) exploreYield 裡多呼叫 countAction（行動次數會變 4）。
        run("反例 一般車 20/0 {1,2,2}", new Rover(20, 0), new int[] {1, 2, 2});
        run("反例 重型車 20/0 {1,2,2}", new HeavyRover(20, 0), new int[] {1, 2, 2});
    }

    static void run(String label, Rover rover, int[] script) {
        Mission mission = new Mission(rover);
        mission.run(script);
        String steps = "";
        for (int i = 0; i < mission.getStepCount(); i++) {
            steps += (i == 0 ? "" : ",") + mission.getStep(i).getResult();
        }
        System.out.println(label + " -> 回傳[" + steps + "] 狀態 " + rover.getEnergy() + "/"
                + rover.getSamples() + "/" + rover.getActionCount() + " " + mission.getOutcome()
                + "，已讀 " + mission.getStepCount() + " 步");
    }
}
