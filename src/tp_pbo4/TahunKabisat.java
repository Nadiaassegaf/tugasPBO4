package tp_pbo4;

import java.util.Scanner;

public class TahunKabisat {
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("--- Menentukan Tahun Kabisat ---");
        System.out.print("Masukkan tahun: ");
        int tahun = input.nextInt();
        
        boolean isKabisat = false;
        
        if (tahun % 400 == 0) {
            // Aturan 1: Habis dibagi 400 pasti kabisat
            isKabisat = true;
        } else if (tahun % 4 == 0 && tahun % 100 != 0) {
            // Aturan 2: Habis dibagi 4 TAPI tidak habis dibagi 100
            isKabisat = true;
        }
        
        System.out.println("------------------------------");
        if (isKabisat) {
            System.out.println("tahun ini " + tahun + " adalah TAHUN KABISAT.");
        } else {
            System.out.println("tahun ini " + tahun + " BUKAN tahun kabisat.");
        }
    }
}  