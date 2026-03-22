// PSEUDOCODE
// DECLARE cn, cd, pm, dbms, ml : INTEGER
// DECLARE per : REAL
// READ cn, cd, pm, dbms, ml
// per := (cn + cd + pm + dbms + ml) / 5
// IF per >= 90 THEN PRINT "A+"
// ELSE IF per >= 80 THEN PRINT "A"
// ELSE IF per >= 70 THEN PRINT "B+"
// ELSE IF per >= 60 THEN PRINT "B"
// ELSE IF per >= 50 THEN PRINT "C"
// ELSE IF per >= 40 THEN PRINT "D"
// ELSE PRINT "Fail"
// END IF

import java.util.Scanner;

public class GradeSystemFull {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int cn, cd, pm, dbms, ml;
        double per;

        cn = sc.nextInt();
        cd = sc.nextInt();
        pm = sc.nextInt();
        dbms = sc.nextInt();
        ml = sc.nextInt();

        per = (cn + cd + pm + dbms + ml) / 5.0;

        if (per >= 90) {
            System.out.println("A+");
        } else if (per >= 80) {
            System.out.println("A");
        } else if (per >= 70) {
            System.out.println("B+");
        } else if (per >= 60) {
            System.out.println("B");
        } else if (per >= 50) {
            System.out.println("C");
        } else if (per >= 40) {
            System.out.println("D");
        } else {
            System.out.println("Fail");
        }
    }
}
