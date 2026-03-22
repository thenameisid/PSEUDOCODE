// PSEUDOCODE
// DECLARE x : INTEGER
// DECLARE y : INTEGER
// DECLARE z : INTEGER
// READ x
// z := x * x
// y := x * x * x
// PRINT z
// PRINT y

import java.util.Scanner;

public class SquareCube {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int x, y, z;

        x = sc.nextInt();

        z = x * x;
        y = x * x * x;

        System.out.println(z);
        System.out.println(y);
    }
}