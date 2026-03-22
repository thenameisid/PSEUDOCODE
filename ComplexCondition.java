// PSEUDOCODE
// DECLARE p, q, r : INTEGER
// SET p := 10, q := 30, r := 20
// IF (r > (q + p)) THEN
//     q := q - 1
// ELSE
//     p := p - 2
//     r := r - 2
// END IF
// IF (r > (q + p)) THEN
//     q := q + 5
// ELSE
//     p := p + 2
//     r := r + 2
// END IF
// PRINT p + q + r

public class ComplexCondition {
    public static void main(String[] args) {

        int p = 10, q = 30, r = 20;

        if (r > (q + p)) {
            q = q - 1;
        } else {
            p = p - 2;
            r = r - 2;
        }

        if (r > (q + p)) {
            q = q + 5;
        } else {
            p = p + 2;
            r = r + 2;
        }

        System.out.println(p + q + r);
    }
}