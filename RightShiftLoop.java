// PSEUDOCODE
// DECLARE value, n : INTEGER
// SET value := 32, n := 1
// WHILE value >= n DO
//     value := value >> 1
// END WHILE
// PRINT value

public class RightShiftLoop {
    public static void main(String[] args) {

        int value = 32, n = 1;

        while (value >= n) {
            value = value >> 1;
        }

        System.out.println(value);
    }
}