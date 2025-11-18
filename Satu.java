import java.util.Scanner;
public class Satu {
    public static void main(String[] args) {
        Scanner arzi = new Scanner(System.in);

        double GajiBersihBulanan = 0;

        System.out.print("masukkan gaji pokok : ");
        double pokok = arzi.nextDouble();

        System.out.print("masukkan tunjangan transport : ");
        double tTransport = arzi.nextDouble();

        System.out.print("masukkan tunjangan makan : ");
        double tMakan = arzi.nextDouble();

        // menghitung rumus
        double potongan = pokok * 0.10;
        GajiBersihBulanan = (pokok - potongan) + tTransport + tMakan;

        System.out.println("\n=== Hasil Gaji Per Bulan ===");
        System.out.printf("Gaji Bersih Per Bulan: %.2f\n", GajiBersihBulanan);

        arzi.close();
    }
}