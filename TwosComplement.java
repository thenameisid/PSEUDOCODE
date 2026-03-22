// PSEUDOCODE
// DECLARE binary : STRING
// FIND 1's complement
// ADD 1 to the result
// PRINT final result

import java.util.Scanner;

public class TwosComplement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String binary = sc.next();
        String ones = "";
        String twos = "";

        // 1's complement
        for (int i = 0; i < binary.length(); i++) {
            ones += (binary.charAt(i) == '0') ? '1' : '0';
        }

        // add 1
        int carry = 1;

        for (int i = ones.length() - 1; i >= 0; i--) {
            int bit = ones.charAt(i) - '0';
            int sum = bit + carry;

            twos = (sum % 2) + twos;
            carry = sum / 2;
        }

        if (carry == 1) {
            twos = "1" + twos;
        }

        System.out.println(twos);
    }
}
