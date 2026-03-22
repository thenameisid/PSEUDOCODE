// PSEUDOCODE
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

public class EvenOdd2D {
    public static void main(String[] args) {

        int[][] a = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        int countEven = 0, countOdd = 0;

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