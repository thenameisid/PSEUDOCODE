// PSEUDOCODE
// DECLARE n, r, b, temp : INTEGER
// SET b := 0
// READ n
// temp := n
// WHILE n > 0 DO
//     r := n MOD 10
//     b := b * 10 + r
//     n := n / 10
// END WHILE
// IF b = temp THEN
//     PRINT "palindrome"
// ELSE
//     PRINT "not palindrome"
// END IF

import java.util.Scanner;

public class PalindromeNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n, r, b = 0, temp;

        n = sc.nextInt();
        temp = n;

        while (n > 0) {
            r = n % 10;
            b = b * 10 + r;
            n = n / 10;
        }

        if (b == temp) {
            System.out.println("palindrome");
        } else {
            System.out.println("not palindrome");
        }
    }
}