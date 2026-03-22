// PSEUDOCODE
// DECLARE a : ARRAY[0..4] OF INTEGER
// FOR i := 0 TO 4 DO
//     READ a[i]
// END FOR
// FOR i := 0 TO 4 DO
//     PRINT a[i]
// END FOR

import java.util.Scanner;

public class ArrayInputOutput {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] a = new int[5];

        for (int i = 0; i < 5; i++) {
            a[i] = sc.nextInt();
        }

        for (int i = 0; i < 5; i++) {
            System.out.println(a[i]);
        }
    }
}