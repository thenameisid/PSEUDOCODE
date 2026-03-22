// PSEUDOCODE
// DECLARE binary : STRING
// READ binary
// FOR each bit in binary DO
//     IF bit = 0 THEN replace with 1
//     ELSE replace with 0
// PRINT result

import java.util.Scanner;

public class OnesComplement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String binary, result = "";

        binary = sc.next();

        for (int i = 0; i < binary.length(); i++) {
            if (binary.charAt(i) == '0') {
                result += '1';
            } else {
                result += '0';
            }
        }

        System.out.println(result);
    }
}