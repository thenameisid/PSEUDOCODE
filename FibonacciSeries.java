// PSEUDOCODE
// DECLARE n, prev, next, sum : INTEGER
// SET prev := 0, next := 1
// READ n
// PRINT prev, next
// WHILE sum <= n DO
//     sum := prev + next
//     PRINT sum
//     prev := next
//     next := sum
// END WHILE

import java.util.Scanner;

public class FibonacciSeries {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n;
        int prev = 0, next = 1;

        n = sc.nextInt();

        System.out.print(prev + " " + next + " ");

        int sum;
        while (true) {
            sum = prev + next;
            if (sum > n) break;

            System.out.print(sum + " ");
            prev = next;
            next = sum;
        }
    }
}