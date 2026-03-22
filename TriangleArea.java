// PSEUDOCODE
// PROCEDURE area(base : INTEGER, height : REAL)
//     PRINT (1/2) * base * height
// END PROCEDURE
// CALL area(6, 3)

public class TriangleArea {
    public static void area(int base, double height) {
        double result = 0.5 * base * height;
        System.out.println(result);
    }

    public static void main(String[] args) {
        area(6, 3);
    }
}