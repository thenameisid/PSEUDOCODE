// PSEUDOCODE
// DECLARE a, b, c : INTEGER
// SET a := 2, b := 5, c := 10
// FOR c := 3 TO 6 DO
//     a := (a + a) + a
//     a := (a ^ 1) + c
// END FOR
// b := (5 + 7) + a
// PRINT a + b

public class BitwiseLoop {
    public static void main(String[] args) {

        int a = 2, b = 5, c = 10;

        for (c = 3; c <= 6; c++) {
            a = (a + a) + a;
            a = (a ^ 1) + c;
        }

        b = (5 + 7) + a;

        System.out.println(a + b);
    }
}