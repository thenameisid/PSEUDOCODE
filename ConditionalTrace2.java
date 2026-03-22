// PSEUDOCODE
// DECLARE x, y, z : INTEGER
// SET x := 10, y := 16, z := 3
// IF x > y THEN
//     x := y
// ELSE
//     y := z
// END IF
// IF z > y THEN
//     z := y
// ELSE
//     y := z
// END IF
// PRINT x + y + z

public class ConditionalTrace2 {
    public static void main(String[] args) {

        int x = 10, y = 16, z = 3;

        if (x > y) {
            x = y;
        } else {
            y = z;
        }

        if (z > y) {
            z = y;
        } else {
            y = z;
        }

        System.out.println(x + y + z);
    }
}