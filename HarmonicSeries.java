// PSEUDOCODE
// DECLARE n : INTEGER
// DECLARE sum : REAL
// READ n
// sum := 0
// FOR i := 1 TO n DO
//     sum := sum + 1/i
// END FOR
// PRINT sum

import java.util.Scanner;

public class HarmonicSeries {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n;
        double sum = 0;

        n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            sum += 1.0 / i;
        }

        System.out.println(sum);
    }
}