// JANGAN DICOPY BANG WKWK

import java.util.Scanner;

public class Kedua {
    public static void main(String[] args) {
        Scanner ezi = new Scanner(System.in);

        System.out.print("1. Hitung Gaji Per Bulan \n");
        System.out.print("2. Hitung Gaji Per Tahun \n");
        System.out.print("3. Total Potongan Kesehatan Setahun \n");
        System.out.print("4. Keluar \n");
        System.out.print("kamu ingin melakukan apa (1 - 4) : ");
        int menu = ezi.nextInt();
        int menuPilihan;

        switch(menu) {
            case 1: // Hitung Gaji Per Bulan + klasifikasi
                menuPilihan = 1;
                System.out.print("Masukkan gaji per bulan: ");
                double gajiBulan = ezi.nextDouble();
                System.out.printf("Gaji per tahun: %.2f\n", gajiBulan * 12);
                if (gajiBulan <= 5000000) {
                    System.out.println("pendapatan kecil");
                } else if (gajiBulan <= 5000000 && gajiBulan == 10000000) {
                    System.out.println("pendapatan sedang");
                } else {
                    System.out.println("pendapatan besar");
                }
                break;
            case 2: // Hitung Gaji Per Tahun
                menuPilihan = 2;
                System.out.print("Masukkan gaji per tahun: ");
                double gaji = ezi.nextDouble();
                System.out.printf("Gaji per tahun: %.2f\n", gaji * 12);
                if(gaji == 0) {
                    System.out.println("bahwa data belum tersedia");
                }
                break;
            case 3: // Total potongan kesehatan setahun
                menuPilihan = 3;
                System.out.print("Masukkan potongan kesehatan per bulan: ");
                double potongan = ezi.nextDouble();
                System.out.printf("Total potongan kesehatan setahun: %.2f\n", potongan * 12);
                if(potongan == 0) {
                    System.out.println("bahwa data belum tersedia");
                }
                break;
            case 4: // Keluar
                menuPilihan = 4;
                System.out.println("Keluar. Anda telah keluar!");
                System.out.println(menuPilihan);
                if (menu == 4) {
                    System.out.println(menuPilihan);
                }
                break;
            default:
                System.out.println("pilihan anda tidak valid");
                ezi.close();
                return;
        }

        ezi.close();
    }
}
