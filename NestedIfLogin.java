// PSEUDOCODE
// DECLARE uid : STRING
// DECLARE pass : STRING
// READ uid
// READ pass
// IF uid = "UIT" THEN
//     IF pass = "UIT" THEN
//         PRINT "welcome"
//     ELSE
//         PRINT "invalid password"
//     END IF
// ELSE
//     PRINT "invalid uid"
// END IF

import java.util.Scanner;

public class NestedIfLogin {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String uid, pass;

        uid = sc.next();
        pass = sc.next();

        if (uid.equals("UIT")) {
            if (pass.equals("UIT")) {
                System.out.println("welcome");
            } else {
                System.out.println("invalid password");
            }
        } else {
            System.out.println("invalid uid");
        }
    }
}