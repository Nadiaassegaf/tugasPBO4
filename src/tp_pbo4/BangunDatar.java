package tp_pbo4;

import java.util.Scanner;

public class BangunDatar {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        int pilihan;
        double luas;

        System.out.println("--- Perhitungan Luas Bangun Datar ---");
        System.out.println("1. Luas Persegi");
        System.out.println("2. Luas Segitiga");
        System.out.println("3. Luas Lingkaran");
        System.out.println("4. Luas Trapesium");
        System.out.println("5. Luas Layang-layang");
        System.out.print("Pilih perhitungan (1-5): ");
        pilihan = input.nextInt();

        switch (pilihan) {
            case 1: 
                System.out.print("Masukkan panjang Sisi: ");
                double sisi = input.nextDouble();
                luas = sisi * sisi;
                System.out.println("Luas Persegi adalah:"+ luas);
                break;
                
            case 2: 
                System.out.print("Masukkan Alas: ");
                double alas = input.nextDouble();
                System.out.print("Masukkan Tinggi: ");
                double tinggi = input.nextDouble();
                luas = 0.5 * alas * tinggi;
                System.out.println("Luas Segitiga adalah: "+ luas);
                break;
                
            case 3: 
                final double PI = 3.14;
                System.out.print("Masukkan Jari-jari (r): ");
                double r = input.nextDouble();
                luas = PI * r * r;
                System.out.println("Luas Lingkaran adalah: "+ luas);
                break;
                
            case 4: 
                System.out.print("Masukkan sisi sejajar A: ");
                double sisiA = input.nextDouble();
                System.out.print("Masukkan sisi sejajar B: ");
                double sisiB = input.nextDouble();
                System.out.print("Masukkan Tinggi: ");
                tinggi = input.nextDouble();
                luas = 0.5 * (sisiA + sisiB) * tinggi;
                System.out.println("Luas Trapesium adalah: "+ luas);
                break;
                
            case 5: 
                System.out.print("Masukkan Diagonal 1 (d1): ");
                double d1 = input.nextDouble();
                System.out.print("Masukkan Diagonal 2 (d2): ");
                double d2 = input.nextDouble();
                luas = 0.5 * d1 * d2;
                System.out.println("Luas Layang-layang adalah: "+ luas);
                break;
                
            default:
                System.out.println("Pilihan tidak valid.");
                break;
        }
    }
}
