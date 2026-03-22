// PSEUDOCODE
// DECLARE n, count : INTEGER
// READ n
// count := 0
// WHILE n > 0 DO
//     n := n / 10
//     INCREMENT count
// END WHILE
// PRINT count

import java.util.Scanner;

public class CountDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n, count = 0;

        n = sc.nextInt();

        while (n > 0) {
            n = n / 10;
            count++;
        }

        System.out.println(count);
    }
}