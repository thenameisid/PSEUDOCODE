// PSEUDOCODE
// DECLARE n, r, sum : INTEGER
// READ n
// sum := 0
// WHILE n > 0 DO
//     r := n MOD 10
//     sum := sum + r
//     n := n / 10
// END WHILE
// PRINT sum

import java.util.Scanner;

public class SumOfDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n, r, sum = 0;

        n = sc.nextInt();

        while (n > 0) {
            r = n % 10;
            sum += r;
            n = n / 10;
        }

        System.out.println(sum);
    }
}