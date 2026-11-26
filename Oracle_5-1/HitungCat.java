import java.util.Scanner;
import java.util.Locale;

public class HitungCat {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        input.useLocale(Locale.US);

        double tinggi, panjang, lebar;
        double luasDinding, luasLangit, totalLuas;
        double sisaLuas;
        int ember5Liter = 0;
        int ember1Liter = 0;
        double totalHarga;

        System.out.println("---> HITUNG KEBUTUHAN CAT <---");

        System.out.print("Masukkan tinggi ruangan (feet): ");
        tinggi = input.nextDouble();

        System.out.print("Masukkan panjang ruangan (feet): ");
        panjang = input.nextDouble();

        System.out.print("Masukkan lebar ruangan (feet): ");
        lebar = input.nextDouble();

        // Menghitung luas dinding
        luasDinding = 2 * tinggi * (panjang + lebar);

        // Menghitung luas langit-langit
        luasLangit = panjang * lebar;

        // Total luas yang dicat
        totalLuas = luasDinding + luasLangit;

        // Menghitung ember cat 5 liter
        ember5Liter = (int) (totalLuas / 1500);

        // Menghitung sisa luas
        sisaLuas = totalLuas - (ember5Liter * 1500);

        // Menentukan pembelian ember yang paling murah
        if (sisaLuas > 900) {
            ember5Liter++;
        } else {
            ember1Liter = (int) Math.ceil(sisaLuas / 300);
        }

        // Menghitung total harga
        totalHarga = (ember5Liter * 15) + (ember1Liter * 4);

        System.out.println("\n---> HASIL PERHITUNGAN <---");
        System.out.println("Luas dinding       : " + luasDinding + " sqft");
        System.out.println("Luas langit-langit : " + luasLangit + " sqft");
        System.out.println("Total luas cat     : " + totalLuas + " sqft");

        System.out.println("\nJumlah ember 5 liter : " + ember5Liter);
        System.out.println("Jumlah ember 1 liter : " + ember1Liter);
        System.out.println("Total biaya          : $" + totalHarga);

        input.close();
    }
}