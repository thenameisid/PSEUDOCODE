// PSEUDOCODE
// DECLARE p, q, r : INTEGER
// SET p := 4, q := 6, r := 5
// q := (r AND p) OR q
// IF ((6 + p) AND (7 AND r)) > (q >> 1) THEN
//     p := p + 2
// END IF
// PRINT p + q + r

public class ExpressionEval {
    public static void main(String[] args) {

        int p = 4, q = 6, r = 5;

        q = (r & p) | q;

        if (((6 + p) & (7 & r)) > (q >> 1)) {
            p = p + 2;
        }

        System.out.println(p + q + r);
    }
}
