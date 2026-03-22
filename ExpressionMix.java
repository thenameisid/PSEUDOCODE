// PSEUDOCODE
// DECLARE a, b, c : INTEGER
// SET a := 7, b := 8, c := 9
// IF ((a & b & c) < (c + a)) THEN
//     b := b + a
// END IF
// a := a ^ b
// PRINT a + b + c

public class ExpressionMix {
    public static void main(String[] args) {

        int a = 7, b = 8, c = 9;

        if ((a & b & c) < (c + a)) {
            b = b + a;
        }

        a = a ^ b;

        System.out.println(a + b + c);
    }
}