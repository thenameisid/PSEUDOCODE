// PSEUDOCODE
// DECLARE n, r, sum, temp : INTEGER
// READ n
// temp := n
// sum := 0
// WHILE n > 0 DO
//     r := n MOD 10
//     sum := sum + r*r*r
//     n := n / 10
// END WHILE
// IF sum = temp THEN
//     PRINT "Armstrong"
// ELSE
//     PRINT "Not Armstrong"
// END IF

import java.util.Scanner;

public class ArmstrongNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n, r, sum = 0, temp;

        n = sc.nextInt();
        temp = n;

        while (n > 0) {
            r = n % 10;
            sum += r * r * r;
            n = n / 10;
        }

        if (sum == temp) {
            System.out.println("Armstrong");
        } else {
            System.out.println("Not Armstrong");
        }
    }
}