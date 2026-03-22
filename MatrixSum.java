// PSEUDOCODE
// DECLARE a : ARRAY[0..1][0..1] OF INTEGER
// DECLARE sum : INTEGER
// FOR r := 0 TO 1 DO
//     FOR c := 0 TO 1 DO
//         READ a[r][c]
//     END FOR
// END FOR
// sum := 0
// FOR r := 0 TO 1 DO
//     FOR c := 0 TO 1 DO
//         sum := sum + a[r][c]
//     END FOR
// END FOR
// PRINT sum

import java.util.Scanner;

public class MatrixSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] a = new int[2][2];
        int sum = 0;

        for (int r = 0; r < 2; r++) {
            for (int c = 0; c < 2; c++) {
                a[r][c] = sc.nextInt();
            }
        }

        for (int r = 0; r < 2; r++) {
            for (int c = 0; c < 2; c++) {
                sum += a[r][c];
            }
        }

        System.out.println(sum);
    }
}