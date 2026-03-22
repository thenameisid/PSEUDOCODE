// PSEUDOCODE
// DECLARE x : INTEGER
// DECLARE y : INTEGER
// DECLARE z : INTEGER
// READ x
// READ y
// z := x + y
// PRINT z

import java.util.Scanner;

public class SumTwoNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int x, y, z;

        x = sc.nextInt();
        y = sc.nextInt();

        z = x + y;

        System.out.println(z);
    }
}