// PSEUDOCODE
// DECLARE a, b, c : INTEGER
// SET b := 0, c := 0
// FOR a := 1 TO 5 DO
//     PRINT c
//     b := b + 1
//     c := c + b
// END FOR

public class LoopAccumulation2 {
    public static void main(String[] args) {

        int a, b = 0, c = 0;

        for (a = 1; a <= 5; a++) {
            System.out.println(c);
            b = b + 1;
            c = c + b;
        }
    }
}