package tp_pbo4;

import java.util.Scanner;

public class NamaHari_switch_case {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String namaHari;
        
        System.out.println("menampilkan nama hari : ");
        System.out.print("tampilkan hari kode hari (1-7): ");
        int kodehari = input.nextInt();
        
        switch(kodehari){
            case 1:
                namaHari = "senin";
                break;
            case 2:
                namaHari = "selasa";
                break;
            case 3:
                namaHari = "rabu";
                break;
            case 4:
                namaHari = "kamis";
                break;
            case 5:
                namaHari = "jum'at";
                break;
            case 6:
                namaHari = "Sabtu";
                break;
            case 7:
                namaHari = "minggu";
                break;
            default:
                namaHari = "kode tidak ada ";
                break;
        }
        
        System.out.println("hari ke "+ kodehari +" adalah hari  "+ namaHari);
    }
}
