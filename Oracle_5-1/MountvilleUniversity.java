import java.util.Scanner;
import java.util.Locale;

public class MountvilleUniversity {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        input.useLocale(Locale.US);

        double GPA;
        int SAT;
        int jumlahSiswa;
        boolean valedictorian;
        boolean salutatorian;
        boolean diterima = false;

        System.out.println("...> MOUNTVILLE UNIVERSITY <...");

        System.out.print("Masukkan GPA: ");
        GPA = input.nextDouble();

        System.out.print("Masukkan skor SAT: ");
        SAT = input.nextInt();

        System.out.print("Masukkan jumlah siswa di sekolah: ");
        jumlahSiswa = input.nextInt();

        System.out.print("Apakah Anda Valedictorian? (true/false): ");
        valedictorian = input.nextBoolean();

        System.out.print("Apakah Anda Salutatorian? (true/false): ");
        salutatorian = input.nextBoolean();

        if (((valedictorian || salutatorian) && jumlahSiswa >= 1400) ||
            (GPA >= 4.0 && SAT >= 1100) ||
            (GPA >= 3.5 && SAT >= 1300) ||
            (GPA >= 3.0 && SAT >= 1500)) {

            diterima = true;
        }

        if (diterima) {
            System.out.println("Congratulations! You are accepted at Mountville University.");
        } else {
            System.out.println("Sorry, you are not accepted at Mountville University.");
        }

        input.close();
    }
}