// PSEUDOCODE
// DECLARE arr : ARRAY[0..5] OF INTEGER
// DECLARE sum : INTEGER
// FOR i := 0 TO 5 DO
//     READ arr[i]
// END FOR
// sum := 0
// FOR i := 0 TO 5 DO
//     sum := sum + arr[i]
// END FOR
// PRINT sum

import java.util.Scanner;

public class ArraySum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] arr = new int[6];
        int sum = 0;

        for (int i = 0; i < 6; i++) {
            arr[i] = sc.nextInt();
        }

        for (int i = 0; i < 6; i++) {
            sum += arr[i];
        }

        System.out.println(sum);
    }
}
