package tp_pbo4;

import java.util.Scanner;

public class GajiKaryawan_nastedIF {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("==menghitung Gaji Pegawai==");
        System.out.print("NIK Pegawai : ");
        String NIK = input.nextLine();
        System.out.print("Nama Pegawai : ");
        String nama = input.nextLine();
        System.out.println("== kode pegawai ==");
        System.out.println("kode 1 = menikah ");
        System.out.println("kode 2 = belum menikah ");
        System.out.println("kode 3 = cerai");
        System.out.println("kode 4 = menikah punya anak ");
        System.out.print("kode golongan pegawai (1-4) : ");
        int kode = input.nextInt();
        System.out.print("status menikah : ");
        int pilihan = input.nextInt();
        System.out.print("jumlah anak : ");
        int jumlah = input.nextInt();
        
       double gajipokok = 0;
       String ketgolongan = "";
       
       if(kode == 1){
           gajipokok = 1200000;
           ketgolongan = "menikah";
       }else if(kode == 2){
           gajipokok = 1500000;
           ketgolongan = "Belum Menikah";
       }else if(kode == 3){
           gajipokok = 1750000;
           ketgolongan = "cerai";
       }else if(kode == 4){
           gajipokok = 2000000;
           ketgolongan = "Menikah dan Punya anak";
       }else{
           System.out.println("tidak valid ");
           return;
       }
       
       //tunjangan pasangan (10% dari gaji pokok)
       //pilihan 1 = menikah 
       //pilihan 2 = belum menikah 
       double Tpasangan = 0;
       if (pilihan == 1){
           Tpasangan = 0.10 * gajipokok;
       }
       
       //tunjangan anak (5% dari gaji pokok)
       double Tanak = 0;
       if(jumlah > 0){
           Tanak = (0.5 * gajipokok)* jumlah;
       }
       
       // 5. Hitung Gaji Bersih (Gaji Pokok + Tunjangan Pasangan + Tunjangan Anak)
       double gajibersih = gajipokok+Tpasangan+Tanak;
       
        System.out.println("== Rincian Gaji Karyawan ==");
        System.out.println("NIK pegawai : "+ NIK);
        System.out.println("Nama Pegawai : "+ nama);
        System.out.println("== Tunjangan Pegawai ==");
        System.out.println("Tunjangan Pasangan : "+ Tpasangan );
        System.out.println("Tunjangan Anak : "+ Tanak);
        System.out.println("== Gaji Bersih Pegawai ==");
        System.out.println("total gaji bersih : "+ gajibersih);
    }
}
