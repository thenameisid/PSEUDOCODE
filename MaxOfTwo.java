// PSEUDOCODE
// PROCEDURE max(x : INTEGER, y : INTEGER)
//     IF x > y THEN
//         PRINT x
//     ELSE
//         PRINT y
//     END IF
// END PROCEDURE
// CALL max(100, 11)

public class MaxOfTwo {
    public static void max(int x, int y) {
        if (x > y) {
            System.out.println(x);
        } else {
            System.out.println(y);
        }
    }

    public static void main(String[] args) {
        max(100, 11);
    }
}