// PSEUDOCODE
// DECLARE X : ARRAY[0..1][0..1] OF INTEGER
// FOR r := 0 TO 1 DO
//     FOR c := 0 TO 1 DO
//         READ X[r][c]
//     END FOR
// END FOR
// FOR r := 0 TO 1 DO
//     FOR c := 0 TO 1 DO
//         PRINT X[r][c]
//     END FOR
// END FOR

import java.util.Scanner;

public class MatrixInputOutput {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] X = new int[2][2];

        // Input
        for (int r = 0; r < 2; r++) {
            for (int c = 0; c < 2; c++) {
                X[r][c] = sc.nextInt();
            }
        }

        // Output
        for (int r = 0; r < 2; r++) {
            for (int c = 0; c < 2; c++) {
                System.out.print(X[r][c] + " ");
            }
            System.out.println();
        }
    }
}