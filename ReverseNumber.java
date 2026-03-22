// PSEUDOCODE
// DECLARE n, r, b : INTEGER
// SET b := 0
// READ n
// WHILE n > 0 DO
//     r := n MOD 10
//     b := b * 10 + r
//     n := n / 10
// END WHILE
// PRINT b

import java.util.Scanner;

public class ReverseNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n, r, b = 0;

        n = sc.nextInt();

        while (n > 0) {
            r = n % 10;
            b = b * 10 + r;
            n = n / 10;
        }

        System.out.println(b);
    }
}