// PSEUDOCODE
// FUNCTION Abso(a : REAL) RETURN REAL
//     IF a >= 0 THEN
//         RETURN a
//     ELSE
//         RETURN -a
// END FUNCTION
// PRINT Abso(5)
// PRINT Abso(-5)

public class AbsoluteValue {
    public static double abso(double a) {
        if (a >= 0) {
            return a;
        } else {
            return -a;
        }
    }

    public static void main(String[] args) {
        System.out.println(abso(5));
        System.out.println(abso(-5));
    }
}