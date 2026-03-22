// PSEUDOCODE
// DECLARE X, Y, Z : ARRAY[0..2][0..2] OF INTEGER
// FOR r := 0 TO 2 DO
//     FOR c := 0 TO 2 DO
//         READ X[r][c]
//         READ Y[r][c]
//     END FOR
// END FOR
// FOR r := 0 TO 2 DO
//     FOR c := 0 TO 2 DO
//         Z[r][c] := X[r][c] - Y[r][c]
//     END FOR
// END FOR
// FOR r := 0 TO 2 DO
//     FOR c := 0 TO 2 DO
//         PRINT Z[r][c]
//     END FOR
// END FOR

import java.util.Scanner;

public class MatrixSubtraction {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] X = new int[3][3];
        int[][] Y = new int[3][3];
        int[][] Z = new int[3][3];

        // Input
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                X[r][c] = sc.nextInt();
                Y[r][c] = sc.nextInt();
            }
        }

        // Subtraction
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                Z[r][c] = X[r][c] - Y[r][c];
            }
        }

        // Output
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                System.out.print(Z[r][c] + " ");
            }
            System.out.println();
        }
    }
}