// PSEUDOCODE
// DECLARE a, b, c : INTEGER
// SET b := 4, c := 5
// FOR a := 1 TO 4 DO
//     PRINT c
//     b := b - 1
//     c := c + b
// END FOR

public class ForUpdateExample {
    public static void main(String[] args) {

        int a, b = 4, c = 5;

        for (a = 1; a <= 4; a++) {
            System.out.println(c);
            b = b - 1;
            c = c + b;
        }
    }
}