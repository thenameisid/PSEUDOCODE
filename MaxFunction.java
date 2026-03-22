// PSEUDOCODE
// FUNCTION max(a : INTEGER, b : INTEGER) RETURN INTEGER
//     IF a > b THEN
//         RETURN a
//     ELSE
//         RETURN b
// END FUNCTION
// PRINT max(23,16)

public class MaxFunction {
    public static int max(int a, int b) {
        if (a > b) {
            return a;
        } else {
            return b;
        }
    }

    public static void main(String[] args) {
        System.out.println(max(23, 16));
    }
}