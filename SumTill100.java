// PSEUDOCODE
// SET x := 0
// SET n := 1
// WHILE n <= 100 DO
//     x := x + n
//     n := n + 1
// END WHILE
// PRINT x

public class SumTill100 {
    public static void main(String[] args) {

        int x = 0, n = 1;

        while (n <= 100) {
            x = x + n;
            n = n + 1;
        }

        System.out.println(x);
    }
}