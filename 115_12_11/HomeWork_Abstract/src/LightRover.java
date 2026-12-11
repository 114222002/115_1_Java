public class LightRover extends Rover {
    public LightRover(int energy, int samples) {
        super(energy, samples);
    }

    @Override
    protected int exploreYield() {
        return 1;
    }
}