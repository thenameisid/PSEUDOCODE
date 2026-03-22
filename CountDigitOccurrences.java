// PSEUDOCODE
// DECLARE num, r, d, count : INTEGER
// READ num, d
// count := 0
// WHILE num > 0 DO
//     r := num MOD 10
//     num := num / 10
//     IF r = d THEN
//         INCREMENT count
// END WHILE
// PRINT count

import java.util.Scanner;

public class CountDigitOccurrences {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int num, r, d, count = 0;

        num = sc.nextInt();
        d = sc.nextInt();

        while (num > 0) {
            r = num % 10;
            num = num / 10;

            if (r == d) {
                count++;
            }
        }

        System.out.println(count);
    }
}