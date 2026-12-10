// 課後作業 路線 A：SurveyRover（精細採樣車）
// 需求：探索成本仍是 6 格，但一次只得 1 份樣本；其他規則全部沿用 Rover。
// 只覆寫產量方法，不重複宣告父類別狀態，也不重寫 execute。
public class SurveyRover extends Rover {
    public SurveyRover(int energy, int samples) {
        super(energy, samples);
    }

    @Override
    protected int exploreYield() {
        return 1;
    }
}
