// PSEUDOCODE
// PROCEDURE cube(x : INTEGER)
//     PRINT x * x * x
// END PROCEDURE
// CALL cube(2)

public class CubeProcedure {
    public static void cube(int x) {
        System.out.println(x * x * x);
    }

    public static void main(String[] args) {
        cube(2);
    }
}