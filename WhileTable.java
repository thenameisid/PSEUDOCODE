// PSEUDOCODE
// DECLARE i : INTEGER
// DECLARE num : INTEGER
// READ num
// SET i := 1
// WHILE i <= 10 DO
//     PRINT num * i
//     INCREMENT i
// END WHILE

// import java.util.Scanner;

// public class WhileTable {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);

//         int i = 1, num;

//         num = sc.nextInt();

//         while (i <= 10) {
//             System.out.println(num * i);
//             i++;
//         }
//     }
// }


// PSEUDOCODE
// FOR i := 1 TO 10 DO
//     PRINT i
// END FOR

// public class WhileTable {
//     public static void main(String[] args) {

//         for (int i = 1; i <= 10; i++) {
//             System.out.println(i);
//         }
//     }
// }


// PSEUDOCODE
// DECLARE num : INTEGER
// READ num
// FOR i := 1 TO 10 DO
//     PRINT num * i
// END FOR

// import java.util.Scanner;

// public class WhileTable {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);

//         int num = sc.nextInt();

//         for (int i = 1; i <= 10; i++) {
//             System.out.println(num * i);
//         }
//     }
// }


// PSEUDOCODE
// FOR i := 10 TO 1 STEP -1 DO
//     PRINT i
// END FOR

public class WhileTable {
    public static void main(String[] args) {

        for (int i = 10; i >= 1; i--) {
            System.out.println(i);
        }
    }
}