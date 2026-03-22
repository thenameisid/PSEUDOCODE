// PSEUDOCODE
// DECLARE num : INTEGER
// READ num
// IF num >= 0 THEN
//     PRINT "positive"
// ELSE
//     PRINT "negative"
// END IF

import java.util.Scanner;

public class PositiveNegative {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int num;

        num = sc.nextInt();

        if (num >= 0) {
            System.out.println("positive");
        } else {
            System.out.println("negative");
        }
    }
}
