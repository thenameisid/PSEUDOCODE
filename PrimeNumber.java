// PSEUDOCODE
// DECLARE n : INTEGER
// READ n
// FOR i := 2 TO n-1 DO
//     IF n MOD i = 0 THEN
//         PRINT "Not Prime"
//         BREAK
// END FOR
// IF no divisor found THEN
//     PRINT "Prime"

import java.util.Scanner;

public class PrimeNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        boolean isPrime = true;

        if (n <= 1) isPrime = false;

        for (int i = 2; i < n; i++) {
            if (n % i == 0) {
                isPrime = false;
                break;
            }
        }

        if (isPrime) {
            System.out.println("Prime");
        } else {
            System.out.println("Not Prime");
        }
    }
}
