package fixture;

public class DuSample {
    public int classify(int score, boolean bonus) {
        int result;
        if (score >= 75 && bonus) {
            result = 1;
        } else {
            result = 0;
        }
        return result;
    }
}
