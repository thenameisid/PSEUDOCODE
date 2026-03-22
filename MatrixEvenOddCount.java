// PSEUDOCODE
// DECLARE a : ARRAY[0..2][0..2] OF INTEGER
// DECLARE countEven, countOdd : INTEGER
// FOR r := 0 TO 2 DO
//     FOR c := 0 TO 2 DO
//         READ a[r][c]
//     END FOR
// END FOR
// SET countEven := 0
// SET countOdd := 0
// FOR r := 0 TO 2 DO
//     FOR c := 0 TO 2 DO
//         IF a[r][c] MOD 2 = 0 THEN
//             countEven := countEven + 1
//         ELSE
//             countOdd := countOdd + 1
//         END IF
//     END FOR
// END FOR
// PRINT countEven, countOdd

import java.util.Scanner;

public class MatrixEvenOddCount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] a = new int[3][3];
        int countEven = 0, countOdd = 0;

        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                a[r][c] = sc.nextInt();
            }
        }

        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                if (a[r][c] % 2 == 0) {
                    countEven++;
                } else {
                    countOdd++;
                }
            }
        }

        System.out.println("Even: " + countEven);
        System.out.println("Odd: " + countOdd);
    }
}