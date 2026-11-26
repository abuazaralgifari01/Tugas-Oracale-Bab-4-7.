import java.util.Scanner;
import java.util.Arrays;

public class Anagram {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("--> CEK ANAGRAM <--");

        System.out.print("Masukkan kata pertama: ");
        String kata1 = input.nextLine();

        System.out.print("Masukkan kata kedua: ");
        String kata2 = input.nextLine();

        // Menghapus spasi dan tanda baca
        kata1 = kata1.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        kata2 = kata2.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();

        // Mengubah string menjadi array karakter
        char[] huruf1 = kata1.toCharArray();
        char[] huruf2 = kata2.toCharArray();

        // Mengurutkan karakter
        Arrays.sort(huruf1);
        Arrays.sort(huruf2);

        // Membandingkan kedua array
        if (Arrays.equals(huruf1, huruf2)) {
            System.out.println("Kedua kata merupakan ANAGRAM.");
        } else {
            System.out.println("Kedua kata BUKAN ANAGRAM.");
        }

        input.close();
    }
}