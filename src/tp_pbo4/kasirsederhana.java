package tp_pbo4;

import java.util.Scanner;

public class kasirsederhana {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double totalbelanja;
        double uangkonsumen;
        double diskon = 0;
        char member;
        
        System.out.println("== Program Kasir Sederhana ==");
        
        System.out.print("total belaja \t : ");
        totalbelanja = input.nextDouble();
        System.out.print("kartu member \t : ");
        member = input.next().charAt(0);
        
        if (member == 'Y') {
            if (totalbelanja > 500000) {
                diskon = 50000;
                System.out.println("Anda mendapat diskon Member: Rp50.000");
            } else if (totalbelanja > 100000) {
                diskon = 15000;
                System.out.println("Anda mendapat diskon Member: Rp15.000");
            }
        } else if (member == 'T') {
            if (totalbelanja > 100000) {
                diskon = 10000;
                System.out.println("Anda mendapat diskon Non-Member: Rp10.000");
            }
        } else {
             System.out.println("Input member tidak valid. Diskon: Rp0.");
        }
        
        double totalbayar = totalbelanja - diskon;
        
        System.out.println("==total belanja==");
        System.out.println("=================");
        System.out.println("Total Belanja Awal : "+ totalbelanja);
        System.out.println("Diskon yang Diberikan : "+ diskon);
        System.out.println("Total yang Harus Dibayar : "+ totalbayar);
        System.out.println("==============================================");
        System.out.print("Masukkan Uang yang Diberikan (Rp): ");
        uangkonsumen = input.nextDouble();
        
        double kembalian = uangkonsumen - totalbayar;
        
        if (kembalian >= 0) {
            System.out.println("Kembalian Pembeli : "+ kembalian);
        } else {
            System.out.println("uang pas / uang kurang ");
        }
        System.out.println("================================================");
    
    }
}
