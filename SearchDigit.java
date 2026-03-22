// PSEUDOCODE
// DECLARE num, r, d : INTEGER
// DECLARE found : BOOLEAN
// READ num, d
// found := false
// WHILE num > 0 DO
//     r := num MOD 10
//     num := num / 10
//     IF r = d THEN
//         found := true
//         BREAK
// END WHILE
// IF found THEN
//     PRINT "search successful"
// ELSE
//     PRINT "search unsuccessful"
// END IF

import java.util.Scanner;

public class SearchDigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int num, r, d;
        boolean found = false;

        num = sc.nextInt();
        d = sc.nextInt();

        while (num > 0) {
            r = num % 10;
            num = num / 10;

            if (r == d) {
                found = true;
                break;
            }
        }

        if (found) {
            System.out.println("search successful");
        } else {
            System.out.println("search unsuccessful");
        }
    }
}