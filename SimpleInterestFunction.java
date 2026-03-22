// PSEUDOCODE
// FUNCTION simint(pa : INTEGER, roi : REAL, noy : REAL)
//     si := (pa * roi * noy) / 100
//     RETURN si
// END FUNCTION
// PRINT simint(12, 3, 4)

public class SimpleInterestFunction {
    public static double simint(int pa, double roi, double noy) {
        double si = (pa * roi * noy) / 100;
        return si;
    }

    public static void main(String[] args) {
        System.out.println(simint(12, 3, 4));
    }
}