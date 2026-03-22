// PSEUDOCODE
// SET a := 4, b := 4, c := 4
// IF (a & (b ^ b) & c) THEN
//     a := a >> 1
// END IF
// PRINT a + b + c

public class BitwiseExample1 {
    public static void main(String[] args) {

        int a = 4, b = 4, c = 4;

        if ((a & (b ^ b) & c) != 0) {
            a = a >> 1;
        }

        System.out.println(a + b + c);
    }
}