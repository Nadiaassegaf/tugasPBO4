package tp_pbo4;

import java.util.Scanner;

public class Salesman {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("== Pendapatan Salesman ==");
        System.out.print("pendapatan salesman : ");
        double penjualan = input.nextDouble();
        
        double uangjasa = 0;
        double uangkomisi = 0;
        double Tpendapatan;
        
        // Kriteria:
        // a) <= 2.000.000
        // b) > 2.000.000 hingga 5.000.000
        // c) > 5.000.000
        
        if (penjualan <= 2000000) {
            // Kriteria a)
            uangjasa = 100000;
            uangkomisi = 0.10 * penjualan; // 10% dari penjualan
        } else if (penjualan > 2000000 && penjualan <= 5000000) {
            // Kriteria b)
            uangjasa = 200000;
            uangkomisi = 0.15 * penjualan; // 15% dari penjualan
        } else { // penjualan > 5.000.000
            // Kriteria c)
            uangjasa = 300000;
            uangkomisi = 0.20 * penjualan; // 20% dari penjualan
        }
        
        Tpendapatan = uangjasa + uangkomisi;
        
        System.out.println("--- Rincian Pendapatan ---");
        System.out.println("Total Penjualan : "+ penjualan);
        System.out.println("----------------------------------------");
        System.out.println("Uang Jasa : "+ uangjasa);
        System.out.println("Uang Komisi : "+ uangkomisi);
        System.out.println("----------------------------------------");
        System.out.println("Total Pendapatan : "+ Tpendapatan);
       
    }
}
