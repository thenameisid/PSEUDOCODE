// PSEUDOCODE
// FUNCTION add(x : INTEGER, y : INTEGER)
//     RETURN x + y
// END FUNCTION
// CALL add(2,3)

public class FunctionExample {
    public static int add(int x, int y) {
        return x + y;
    }

    public static void main(String[] args) {
        int result = add(2, 3);
        System.out.println(result);
    }
}