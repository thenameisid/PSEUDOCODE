// PSEUDOCODE
// DECLARE n, sum : INTEGER
// READ n
// sum := 0
// FOR i := 1 TO n DO
//     sum := sum + i*i
// END FOR
// PRINT sum

import java.util.Scanner;

public class SumSquares {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n, sum = 0;

        n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            sum += i * i;
        }

        System.out.println(sum);
    }
}