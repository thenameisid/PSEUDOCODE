// PSEUDOCODE
// DECLARE q : INTEGER
// DECLARE z : INTEGER
// DECLARE x : INTEGER
// DECLARE y : INTEGER
// READ x
// READ y
// z := MOD(x, y)
// PRINT z
// q := x + y
// PRINT q

import java.util.Scanner;

public class RemainderAndSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int x, y, z, q;

        x = sc.nextInt();
        y = sc.nextInt();

        z = x % y;   // remainder
        System.out.println(z);

        q = x + y;   // sum
        System.out.println(q);
    }
}