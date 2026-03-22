// PSEUDOCODE
// DECLARE a : ARRAY[0..9] OF INTEGER
// DECLARE min : INTEGER
// FOR i := 0 TO 9 DO
//     READ a[i]
// END FOR
// min := a[0]
// FOR i := 0 TO 9 DO
//     IF a[i] < min THEN
//         min := a[i]
// END IF
// END FOR
// PRINT min

import java.util.Scanner;

public class MinElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] a = new int[10];

        for (int i = 0; i < 10; i++) {
            a[i] = sc.nextInt();
        }

        int min = a[0];

        for (int i = 0; i < 10; i++) {
            if (a[i] < min) {
                min = a[i];
            }
        }

        System.out.println(min);
    }
}