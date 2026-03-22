// PSEUDOCODE
// DECLARE p, q, r : INTEGER
// SET p := 6, q := 4, r := 4
// r := (q + p) + r
// IF ((q + p) < (10 - q)) THEN
//     r := r + 2
//     p := p + r
//     q := (q + r) + r
// END IF
// PRINT p, q, r

public class ConditionalMix2 {
    public static void main(String[] args) {

        int p = 6, q = 4, r = 4;

        r = (q + p) + r;

        if ((q + p) < (10 - q)) {
            r = r + 2;
            p = p + r;
            q = (q + r) + r;
        }

        System.out.println(p + " " + q + " " + r);
    }
}