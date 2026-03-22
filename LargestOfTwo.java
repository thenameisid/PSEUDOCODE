// PSEUDOCODE
// DECLARE num1 : INTEGER
// DECLARE num2 : INTEGER
// READ num1
// READ num2
// IF num1 > num2 THEN
//     PRINT "num1 is greater"
// ELSE
//     PRINT "num2 is greater"
// END IF

import java.util.Scanner;

public class LargestOfTwo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int num1, num2;

        num1 = sc.nextInt();
        num2 = sc.nextInt();

        if (num1 > num2) {
            System.out.println("num1 is greater");
        } else {
            System.out.println("num2 is greater");
        }
    }
}