
import java.util.Scanner;

public class LuasSegitiga {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan alas segitiga: ");
        double b = input.nextDouble();

        System.out.print("Masukkan tinggi segitiga: ");
        double h = input.nextDouble();

        double luas = 0.5 * b * h;

        System.out.println("Luas segitiga = " + luas);

        input.close();
    }
}
