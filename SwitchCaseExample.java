// PSEUDOCODE
// DECLARE value : INTEGER
// READ value
// CASE OF value
//     1: PRINT "one"
//     2: PRINT "two"
//     3: PRINT "three"
//     4: PRINT "four"
// OTHERWISE
//     PRINT "wrong"
// END CASE

import java.util.Scanner;

public class SwitchCaseExample {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int value;

        value = sc.nextInt();

        switch (value) {
            case 1:
                System.out.println("one");
                break;
            case 2:
                System.out.println("two");
                break;
            case 3:
                System.out.println("three");
                break;
            case 4:
                System.out.println("four");
                break;
            default:
                System.out.println("wrong");
        }
    }
}
