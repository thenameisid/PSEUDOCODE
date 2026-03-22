// PSEUDOCODE
// DECLARE num1 : INTEGER
// DECLARE num2 : INTEGER
// READ num1, num2
// IF num1 > num2 THEN
//     PRINT "num1 is greater"
// ELSE IF num1 < num2 THEN
//     PRINT "num2 is greater"
// ELSE
//     PRINT "equal"
// END IF

import java.util.Scanner;

public class CompareTwoNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int num1, num2;

        num1 = sc.nextInt();
        num2 = sc.nextInt();

        if (num1 > num2) {
            System.out.println("num1 is greater");
        } else if (num1 < num2) {
            System.out.println("num2 is greater");
        } else {
            System.out.println("equal");
        }
    }
}