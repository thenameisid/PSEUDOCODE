// PSEUDOCODE
// DECLARE x, y : INTEGER
// SET x := 4, y := 8
// PRINT x
// x := x + y + 1
// WHILE x <= 15 DO
//     (no body)
// END WHILE
// PRINT x

public class SimpleWhileTrace {
    public static void main(String[] args) {

        int x = 4, y = 8;

        System.out.println(x);

        x = x + y + 1;

        while (x <= 15) {
            // no operation
        }

        System.out.println(x);
    }
}