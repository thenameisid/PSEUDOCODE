// PSEUDOCODE
// DECLARE p, q, r : INTEGER
// SET p := 0, q := 2, r := 3
// r := r + p
// q := q + r
// FOR r := 4 TO 7 DO
//     p := (p + r) + q
//     IF (p + q < r - p) OR (r < p) THEN
//         p := (p + 2) + r
//         BREAK
//     END IF
// END FOR
// PRINT p + q

public class LoopBreakComplex {
    public static void main(String[] args) {

        int p = 0, q = 2, r = 3;

        r = r + p;
        q = q + r;

        for (r = 4; r <= 7; r++) {
            p = (p + r) + q;

            if ((p + q < r - p) || (r < p)) {
                p = (p + 2) + r;
                break;
            }
        }

        System.out.println(p + q);
    }
}