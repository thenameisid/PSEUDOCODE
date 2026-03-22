// PSEUDOCODE
// DECLARE x : INTEGER
// READ x
// IF x >= 5 THEN
//     PRINT "x is greater than or equal to 5"
// ELSE
//     PRINT "x is less than 5"
// END IF

import java.util.Scanner;

public class IfElseExample {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int x;

        x = sc.nextInt();

        if (x >= 5) {
            System.out.println("x is greater than or equal to 5");
        } else {
            System.out.println("x is less than 5");
        }
    }
}