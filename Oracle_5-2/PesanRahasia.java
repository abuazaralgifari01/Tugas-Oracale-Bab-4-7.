import java.util.Scanner;

public class PesanRahasia {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int angka;
        String pesan = "";

        System.out.println("=== PROGRAM PENERJEMAH PESAN RAHASIA ===");

        for (int i = 1; i <= 10; i++) {

            System.out.print("Masukkan angka ke-" + i + ": ");
            angka = input.nextInt();

            while (angka < 1 || angka > 7) {
                System.out.println("Angka tidak dikenal! Silakan masukkan angka 1-7.");
                System.out.print("Masukkan angka ke-" + i + ": ");
                angka = input.nextInt();
            }

            switch (angka) {
                case 1:
                    pesan += "D";
                    break;

                case 2:
                    pesan += "W";
                    break;

                case 3:
                    pesan += "E";
                    break;

                case 4:
                    pesan += "L";
                    break;

                case 5:
                    pesan += "H";
                    break;

                case 6:
                    pesan += "O";
                    break;

                case 7:
                    pesan += "R";
                    break;
            }
        }

        System.out.println("\nPesan yang berhasil diuraikan: " + pesan);

        input.close();
    }
}