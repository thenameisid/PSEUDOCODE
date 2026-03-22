// PSEUDOCODE
// DECLARE num : INTEGER
// READ num
// IF num MOD 2 = 0 THEN
//     PRINT "even"
// ELSE
//     PRINT "odd"
// END IF

import java.util.Scanner;

public class EvenOdd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int num;

        num = sc.nextInt();

        if (num % 2 == 0) {
            System.out.println("even");
        } else {
            System.out.println("odd");
        }
    }
}