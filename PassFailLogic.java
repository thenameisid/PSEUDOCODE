// PSEUDOCODE
// DECLARE p, q, r, sum : INTEGER
// SET p := 3, q := 8, r := 1
// sum := p + q + r
// IF (p != 0) AND (sum == 11) AND (q != 0) THEN
//     PRINT "pass"
// ELSE
//     PRINT "fail"
// END IF

public class PassFailLogic {
    public static void main(String[] args) {

        int p = 3, q = 8, r = 1;
        int sum = p + q + r;

        if ((p != 0) && (sum == 11) && (q != 0)) {
            System.out.println("pass");
        } else {
            System.out.println("fail");
        }
    }
}