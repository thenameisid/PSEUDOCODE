// PSEUDOCODE
// FUNCTION AOR(b : REAL, l : REAL) RETURN REAL
//     RETURN l * b
// END FUNCTION
// PRINT AOR(2,3)

public class AreaOfRectangle {
    public static double AOR(double b, double l) {
        return l * b;
    }

    public static void main(String[] args) {
        System.out.println(AOR(2, 3));
    }
}