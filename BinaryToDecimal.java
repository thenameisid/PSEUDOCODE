// PSEUDOCODE
// DECLARE n : INTEGER
// DECLARE binary : STRING
// READ n
// WHILE n > 0 DO
//     remainder := n MOD 2
//     binary := remainder + binary
//     n := n / 2
// PRINT binary

// import java.util.Scanner;

// public class DecimalToBinary {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);

//         int n;
//         String binary = "";

//         n = sc.nextInt();

//         while (n > 0) {
//             int remainder = n % 2;
//             binary = remainder + binary;
//             n = n / 2;
//         }

//         System.out.println(binary);
//     }
// }




// PSEUDOCODE
// DECLARE binary : STRING
// DECLARE decimal : INTEGER
// READ binary
// FOR each digit in binary DO
//     decimal := decimal * 2 + digit
// PRINT decimal

import java.util.Scanner;

public class BinaryToDecimal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String binary;
        int decimal = 0;

        binary = sc.next();

        for (int i = 0; i < binary.length(); i++) {
            decimal = decimal * 2 + (binary.charAt(i) - '0');
        }

        System.out.println(decimal);
    }
}