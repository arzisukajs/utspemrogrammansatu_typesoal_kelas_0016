import java.util.Scanner;
public class Satu {
    public static void main(String[] args) {
        Scanner arzi = new Scanner(System.in);

        System.out.print("masukkan gaji pokok : ");
        double pokok = arzi.nextDouble();

        System.out.print("masukkan tunjangan transport : ");
        double tTransport = arzi.nextDouble();

        System.out.print("masukkan tunjangan makan : ");
        double tMakan = arzi.nextDouble();

        // buat var kesehatan
        double kesehatan = 0.9;

        // menghitung rumus
        double potongan = (pokok) / (kesehatan);
        System.out.println(potongan);

        double gajiBersih = (potongan + tTransport + tMakan);
        System.out.println("hasil dari gaji bersih yang di dapat karyawan : " + gajiBersih);

        arzi.close();
    }
}