package h3;

public class H3_main {
    public static void main(String[] args) {
        int max = 5;
        int fix = 2;
        int wartend = 2;
        boolean istVoll = false;
        if (max - fix >= wartend) {
            fix += wartend;
            wartend = 0;
        } else {
            wartend += fix-max;
            fix = max;
        }
        istVoll = fix == max;
    }
}
