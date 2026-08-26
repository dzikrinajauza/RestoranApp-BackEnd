/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package restoranapp;

import java.util.Scanner;

/**
 *
 * @author dzikr
 */
public class RestoranApp {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
    // 1. INISIASI DATA MENU (MENGGUNAKAN ARRAY)
    // MEMBUAT 8 MENU (4 MAKANAN DAN 4 MINUMAN)
    Menu[] daftarMenu = new Menu[8];
    daftarMenu[0] = new Menu("Nasi Padang", 15000, "Makanan");
    daftarMenu[1] = new Menu("Mie Ayam", 17000, "Makanan");
    daftarMenu[2] = new Menu("Bakso", 15000, "Makanan");
    daftarMenu[3] = new Menu("Ketoprak", 13000, "Makanan");
    daftarMenu[4] = new Menu("Air Mineral", 5000, "Minuman");
    daftarMenu[5] = new Menu("Es Teh Manis", 5000, "Minuman");
    daftarMenu[6] = new Menu("Es jeruk", 7000, "Minuman");
    daftarMenu[7] = new Menu("Kopi", 7000, "Minuman");
    
    // 2. TAMPILAN MENU
    tampilkanMenu(daftarMenu);
    
    // 3. PROSES PEMESANAN
    Scanner input = new Scanner(System.in);
    
    // - Pesanan 1 - (Maksimal 4 menu, jadi akan ditanya 4 kali)
    System.out.println("Masukkan Pesanan: ");
    System.out.print("Masukkan nomor menu 1 (1-8): ");
    int noMenu1 = input.nextInt();
    System.out.print("Masukkan jumlah menu 1: ");
    int qty1 = input.nextInt();
    
     // - Pesanan 2 - (Maksimal 4 menu, jadi akan ditanya 4 kali)
    System.out.println("Masukkan Pesanan: ");
    System.out.print("Masukkan nomor menu 2 (1-8): ");
    int noMenu2 = input.nextInt();
    System.out.print("Masukkan jumlah menu 2: ");
    int qty2 = input.nextInt();
    
     // - Pesanan 3 - (Maksimal 4 menu, jadi akan ditanya 4 kali)
    System.out.println("Masukkan Pesanan: ");
    System.out.print("Masukkan nomor menu 3 (1-8): ");
    int noMenu3 = input.nextInt();
    System.out.print("Masukkan jumlah menu 3: ");
    int qty3 = input.nextInt();
    
     // - Pesanan 4 - (Maksimal 4 menu, jadi akan ditanya 4 kali)
    System.out.println("Masukkan Pesanan: ");
    System.out.print("Masukkan nomor menu 4 (1-8): ");
    int noMenu4 = input.nextInt();
    System.out.print("Masukkan jumlah menu 4: ");
    int qty4 = input.nextInt();
    
    // 4. MENGOLAH PESANAN DAN MENGHITUNG SUBTOTAL
    // -Mengambil objek menu berdasarkan nomor yang di input
    Menu menu1 = getMenuFromNomor(noMenu1, daftarMenu);
    Menu menu2 = getMenuFromNomor(noMenu2, daftarMenu);
    Menu menu3 = getMenuFromNomor(noMenu3, daftarMenu);
    Menu menu4 = getMenuFromNomor(noMenu4, daftarMenu);
    
    // -Hitung subtotal per item (Gunakan 'if' untuk cek jika menu valid)-
    int subtotal1 = 0;
        if (menu1 != null) {
            subtotal1 = menu1.harga * qty1;
        }
    
    int subtotal2 = 0;
        if (menu2 != null) {
            subtotal2 = menu2.harga * qty2;
        }
    
    int subtotal3 = 0;
        if (menu3 != null) {
            subtotal3 = menu3.harga * qty3;
        }
    
    int subtotal4 = 0;
        if (menu4 != null) {
            subtotal4 = menu4.harga * qty4;
        }
    
    // -Hitung total seluruhnya -
    int totalKeseluruhan = subtotal1 + subtotal2 + subtotal3 + subtotal4;
    
    // 5. MENGHITUNG BIAYA LAINNYA (PAJAK, SERVIS, DISKON, PENAWARAN)
    
    double pajak = totalKeseluruhan * 0.10; //pajak 10 persen
    int biayaPelayanan = 20000;
    double diskon = 0;
    int bogoDiscount = 0; //Buy one get one
    String bogoMenuNama = "";
    
    // - Skenario 1 : Diskon 10% jika total > 100.000 -
    if(totalKeseluruhan > 100000) {
        diskon = totalKeseluruhan * 0.10;
    }
    
    // - Skenario 2 : Penawaran BOGO jika total > 50.000 -
    // diberikan gratis untuk item minumim *pertama* yang dipesan
    if (totalKeseluruhan > 50000) {
        if (menu1 != null && menu1.kategori.equals("Minuman")){
            bogoDiscount = menu1.harga;
            bogoMenuNama = menu1.nama;
        } else if (menu2 != null && menu2.kategori.equals("Minuman")){
            bogoDiscount = menu2.harga;
            bogoMenuNama = menu2.nama;
        } else if (menu3 != null && menu3.kategori.equals("Minuman")){
            bogoDiscount = menu3.harga;
            bogoMenuNama = menu3.nama;
        } else if (menu4 != null && menu4.kategori.equals("Minuman")){
            bogoDiscount = menu4.harga;
            bogoMenuNama = menu4.nama;
        }
    }
    
    // Nitung total akhir
    double totalAkhir = totalKeseluruhan + pajak + biayaPelayanan - diskon - bogoDiscount;
    
    // 6. MENCETAK STRUK
    cetakStruk(
        menu1, qty1, subtotal1,
        menu2, qty2, subtotal2,
        menu3, qty3, subtotal3,
        menu4, qty4, subtotal4,
        totalKeseluruhan, pajak, biayaPelayanan, diskon, bogoDiscount, bogoMenuNama, totalAkhir  
    );
}
   public static void tampilkanMenu(Menu[] menu) {
       System.out.println("SELAMAT DATANG DI RESTORAN JINHIT");
       System.out.println("Berikut adalah daftar menu yang tersedia:");
       
       System.out.println("MAKANAN: ");
       System.out.println("1. " + menu[0].nama + "Rp " + menu[0].harga);
       System.out.println("2. " + menu[1].nama + "Rp " + menu[1].harga);
       System.out.println("3. " + menu[2].nama + "Rp " + menu[2].harga);
       System.out.println("4. " + menu[3].nama + "Rp " + menu[3].harga);
       
       System.out.println("MINUMAN: ");
       System.out.println("5. " + menu[4].nama + "Rp " + menu[4].harga);
       System.out.println("6. " + menu[5].nama + "Rp " + menu[5].harga);
       System.out.println("7. " + menu[6].nama + "Rp " + menu[6].harga);
       System.out.println("8. " + menu[7].nama + "Rp " + menu[7].harga); 
   }
   
   public static Menu getMenuFromNomor(int nomor, Menu[] menu) {
       switch (nomor) {
           case 1 -> {
               return menu[0];
            }
           case 2 -> {
               return menu[1];
            }
           case 3 -> {
               return menu[2];
            }
           case 4 -> {
               return menu[3];
            }
           case 5 -> {
               return menu[4];
            }
           case 6 -> {
               return menu[5];
            }
           case 7 -> {
               return menu[6];
            }
           case 8 -> {
               return menu[7];
            }
           default -> {
               // JIKA NOMOR TIDAK VALID AKAN RETURN NULL
               System.out.println("Peringatan: Nomor menu " + nomor + "Tidak Valid. ");
               return null;
            }
       }
   }
   
   // Untuk tampilan cetak struk
   public static void cetakStruk(
           Menu m1, int q1, int s1,
           Menu m2, int q2, int s2,
           Menu m3, int q3, int s3,
           Menu m4, int q4, int s4,
           int total, double pajak, int servis, double diskon, int bogo, String bogoNama,double totalAkhir) {
       
       System.out.println("STRUK PEMBAYARAN");
       System.out.println("Item yang dipesan: ");
       
       // Struktur keputusan untuk hanya mencetak item yang valid (qty > 0 dan menu != null)
       if (m1 != null && q1 > 0) {
           System.out.println(m1.nama + " x" + q1 + "Rp " + s1);
       }
       
       if (m2 != null && q2 > 0) {
           System.out.println(m2.nama + " x" + q2 + "Rp " + s2);
       }
       
       if (m3 != null && q3 > 0) {
           System.out.println(m3.nama + " x" + q3 + "Rp " + s3);
       }
       
       if (m4 != null && q4 > 0) {
           System.out.println(m4.nama + " x" + q4 + "Rp " + s4);
       }
       
       System.out.println("Subtotal Rp " + total);
       System.out.println("Pajak (10%) Rp " + (int)pajak);
       System.out.println("Biaya Pelayanan Rp " + servis);
       
       // Struktur keputusan untuk menampilkan diskon/penawaran jika ADA
       if (diskon > 0) {
           System.out.println("Diskon (10%) -RP " + (int)diskon);
       }
       if (bogo > 0) {
           System.out.println("Penawaran Buy One Get One (" + bogoNama +") -RP " + bogo);
       }
       
       // Membulatkan angka
       System.out.println("TOTAL AKHIR Rp " + (int)totalAkhir);
   }
}  
