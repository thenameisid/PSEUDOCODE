// PSEUDOCODE
// DECLARE radius : REAL
// DECLARE volume : REAL
// READ radius
// volume := (4/3) * 3.14 * radius * radius * radius
// PRINT volume

import java.util.Scanner;

public class SphereVolume {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double radius, volume;

        radius = sc.nextDouble();

        volume = (4.0 / 3.0) * 3.14 * radius * radius * radius;

        System.out.println(volume);
    }
}