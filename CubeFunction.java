// PSEUDOCODE
// FUNCTION cube(a : INTEGER) RETURN INTEGER
//     RETURN a * a * a
// END FUNCTION
// PRINT cube(2)

public class CubeFunction {
    public static int cube(int a) {
        return a * a * a;
    }

    public static void main(String[] args) {
        System.out.println(cube(2));
    }
}