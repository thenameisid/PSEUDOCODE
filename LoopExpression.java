// PSEUDOCODE
// DECLARE p, q, r : INTEGER
// SET q := 13
// FOR p := 1 TO 4 DO
//     r := q MOD p
//     p := p + 5
//     q := p + r
// END FOR
// r := q / 5
// PRINT q, r

public class LoopExpression {
    public static void main(String[] args) {

        int p, q = 13, r;

        for (p = 1; p <= 4; p++) {
            r = q % p;
            p = p + 5;   // yes this is weird but matches pseudocode
            q = p + r;
        }

        r = q / 5;

        System.out.println("q = " + q + ", r = " + r);
    }
}