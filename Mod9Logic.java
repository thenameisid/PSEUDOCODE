// PSEUDOCODE
// DECLARE x : INTEGER
// SET x := 259
// IF x = 0 THEN
//     PRINT "0"
// ELSE IF x MOD 9 = 0 THEN
//     PRINT "9"
// ELSE
//     PRINT x MOD 9
// END IF

public class Mod9Logic {
    public static void main(String[] args) {

        int x = 259;

        if (x == 0) {
            System.out.println("0");
        } else if (x % 9 == 0) {
            System.out.println("9");
        } else {
            System.out.println(x % 9);
        }
    }
}
