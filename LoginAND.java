// PSEUDOCODE
// DECLARE uid : STRING
// DECLARE pass : STRING
// READ uid
// READ pass
// IF uid = "UIT" AND pass = "UIT" THEN
//     PRINT "welcome"
// ELSE
//     PRINT "invalid password/uid"
// END IF

import java.util.Scanner;

public class LoginAND {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String uid, pass;

        uid = sc.next();
        pass = sc.next();

        if (uid.equals("UIT") && pass.equals("UIT")) {
            System.out.println("welcome");
        } else {
            System.out.println("invalid password/uid");
        }
    }
}