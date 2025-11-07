package h1;

public class H1_main {
    public static void main(String[] args) {
        double guthaben = 0;
        double monEingang = 0;
        int rating = 0;
        boolean warnhinweis = false;
        boolean negativ = false;

        negativ = guthaben < 0;
        if (guthaben > 0) {
            rating += 3;
        }
        if (guthaben == 0) {
            rating += 2;
        }
        if (negativ && monEingang >= -guthaben) {
            rating += 1;
        } else {
            rating += -1;
        }
        warnhinweis = negativ && monEingang < -guthaben && rating < 0;
    }
}
