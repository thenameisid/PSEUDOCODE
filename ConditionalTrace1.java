// PSEUDOCODE
// DECLARE x, y, z : INTEGER
// SET x := 10, y := 6, z := 3
// IF x > y THEN
//     x := 2 * y
// ELSE
//     y := z / 2
// END IF
// IF z > y THEN
//     z := 2 * y
// ELSE
//     y := z / 2
// END IF
// PRINT x + y + z

public class ConditionalTrace1 {
    public static void main(String[] args) {

        int x = 10, y = 6, z = 3;

        if (x > y) {
            x = 2 * y;
        } else {
            y = z / 2;
        }

        if (z > y) {
            z = 2 * y;
        } else {
            y = z / 2;
        }

        System.out.println(x + y + z);
    }
}