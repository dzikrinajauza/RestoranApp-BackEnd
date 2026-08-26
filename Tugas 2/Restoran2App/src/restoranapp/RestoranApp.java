/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package restoranapp;

import java.util.Scanner;
import java.util.InputMismatchException;
import java.util.ArrayList;

/**
 *
 * @author dzikr
 */
public class RestoranApp {
    
    // Final disini berarti nilainya gak bisa di ubah (Untuk Scanner)
    private static final ArrayList<Menu> daftarMenu = new ArrayList<>();
    
    private static final Scanner input = new Scanner(System.in);
    
    /**
     * @param args the command line arguments
     */
    
    public static void main(String[] args) {
        //1. Inisiasi data menu saat program pertama kali berjalan
        inisialisasiMenu();
    
        //2. Struktur Pengulangan (do-while) untuk Menu Utama
        //   Disini Menggunakan "Loop" supaya terur berjalan sampai pengguna memilih '0' (Pesanan Selesai)
        int pilihan = -1;
        do {
            tampilkanMenuUtama();
            try {
            // Membaca input sebagai string (untuk menghindari error saat user input teks, bukannya angka)
                String inputStr = input.nextLine();
                pilihan = Integer.parseInt(inputStr);
                
            //3. Buat Struktur Keputusan menggunakan Switch Case untuk Navigasi
                switch (pilihan) {
                    case 1:
                        prosesPemesanan();
                        break; //keluar dari switch
                    case 2:
                        prosesManajemenMenu();
                        break; //keluar dari switch
                    case 0:
                        System.out.println("Terima Kasih Telah Membeli di Restoran Kami");
                        break; //keluar dari switch
                    default:
                        System.out.println("PERINGATAN!!!");
                        System.out.println("Pilihan tidak valid. Silakan coba lagi");
                     
                }
            } catch (NumberFormatException e) {
                // Ketika 'Exception Handling' jika input bukan angka
                System.out.println("PERINGATAN: INPUT HARUS BERUPA ANGKA");
                pilihan = -1; //Set ke nilai non-nol agar loop lanjut
            }
            
            System.out.println(); // Kasih jarak
            
        } while (pilihan != 0); // Kondisi untuk mengulang
        
        input.close(); // Tutup scanner saat program selesai
    }    
    
    // ----- 1. METHOD INISIALISASI MENU -----
    private static void inisialisasiMenu() {
        // MEMBUAT 8 MENU (4 MAKANAN DAN 4 MINUMAN)
        daftarMenu.add(new Menu("Nasi Padang", 15000, "Makanan"));
        daftarMenu.add(new Menu("Mie Ayam", 17000, "Makanan"));
        daftarMenu.add(new Menu("Bakso", 15000, "Makanan"));
        daftarMenu.add(new Menu("Ketoprak", 13000, "Makanan"));
        daftarMenu.add(new Menu("Air Mineral", 5000, "Minuman"));
        daftarMenu.add(new Menu("Es Teh Manis", 5000, "Minuman"));
        daftarMenu.add(new Menu("Es jeruk", 7000, "Minuman"));
        daftarMenu.add(new Menu("Kopi", 7000, "Minuman"));   
    }
    
     // ----- 2. METHOD TAMPILAN (VIEW) -----
        // Menampilkan Menu utama aplikasi (Pelanggan / admin)    
    private static void tampilkanMenuUtama() {
        System.out.println("                      SELAMAT DATANG DI RESTORAN JINHIT                    ");
        System.out.println("ﮩ٨ـﮩﮩ٨ـ♡ﮩ٨ـﮩﮩ٨ ______________________________________________ﮩ٨ـﮩﮩ٨ـ♡ﮩ٨ـﮩﮩ٨ـ");
        System.out.println("");
        System.out.println("");
        System.out.println(" --- Pilih Mode ---  ");
        System.out.println("Masukkan pilihan anda (1, 2 atau 0)....");
        System.out.println("");
        System.out.println("1. Buat pesanan");
        System.out.println("2. Kelola Menu");
        System.out.println("0. Keluar dari aplikasi");
        System.out.print("Masukkan pilihan Anda: ");
    }
    
    //Menggunakan Struktur pengulangan (for-each) untuk menampilkan menu yang dikelompokkan berdasarkan kategori
    private static void tampilkanDaftarMenu() {
        System.out.println(" DAFTAR MENU ");
        System.out.println("");
        System.out.println("   ʚ♡ɞ  Makanan ");
        //Buat loop untuk kategori makanan
        for (int i = 0; i < daftarMenu.size(); i++){
            Menu menu = daftarMenu.get(i);
            //Struktur keputusan (if) = filter kategori
            if (menu.getKategori().equals("Makanan")) {
                // Nomor (i+1) adalah ID menu
                System.out.printf("  %d. %-15s = Rp %,d\n", (i + 1), menu.getNama(), menu.getHarga());
            }
        }
        System.out.println("");
        System.out.println("   ʚ♡ɞ  Minuman ");
        //Buat loop untuk kategori Minuman
        for (Menu menu : daftarMenu) {
            //Struktur keputusan (if) = filter kategori
            if (menu.getKategori().equals("Minuman")) {
                // Disini perlu index untuk nomor, jadi pakai index0f
                int index = daftarMenu.indexOf(menu);
                System.out.printf("  %d. %-15s = Rp %,d\n", (index + 1), menu.getNama(), menu.getHarga());
            }
        }
        System.out.println("_____________________________________________________________________________");
    }
        
    // ----- 3. METHOD ALUR UNTUK PELANGGAN (PEMESANAN) -----    
        
    private static void prosesPemesanan(){
        System.out.println("_____________________________________________________________________________");
        System.out.println("                           -- BUAT PESANAN BARU ---                              ");
        System.out.println("");
        tampilkanDaftarMenu();
        
        
        ArrayList<Menu> itemDipesan = new ArrayList<>();
        ArrayList<Integer> jumlahDipesan = new ArrayList<>();
        
        // 1. Struktur Pengulangan (while true) untuk input pesanan tidak terbatas
        while (true) {
            System.out.print("Masukkan nomor menu (atau ketik 'selesai' untuk lanjut): ");
            String inputPilihan = input.nextLine();

            // Cek kondisi selesai
            if (inputPilihan.equalsIgnoreCase("selesai")) {
                if (itemDipesan.isEmpty()) {
                    System.out.println("Anda belum memesan apapun. Kembali ke menu utama.");
                    return; // Keluar dari method prosesPemesanan
                }
                break; // Keluar dari loop pemesanan
            }

            // Validasi input
            try {
                int noMenu = Integer.parseInt(inputPilihan);

                // Validasi 1: Apakah nomor valid (Struktur Keputusan if)
                if (noMenu < 1 || noMenu > daftarMenu.size()) {
                    System.out.println("PERINGATAN: Nomor menu tidak valid.");
                    continue; // Ulangi loop
                }

                // Ambil menu berdasarkan nomor (index = nomor - 1)
                Menu menuPilihan = daftarMenu.get(noMenu - 1);

                // Validasi 2: Input jumlah
                int qty = 0;
                // Struktur Pengulangan (do-while) untuk validasi jumlah
                do {
                    System.out.print("Masukkan jumlah untuk '" + menuPilihan.getNama() + "': ");
                    try {
                        qty = Integer.parseInt(input.nextLine());
                        if (qty <= 0) {
                            System.out.println("Peringatan: Jumlah harus lebih dari 0.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Peringatan: Input jumlah harus berupa angka.");
                        qty = 0; // Set agar loop do-while mengulang
                    }
                } while (qty <= 0);

                // Simpan pesanan
                itemDipesan.add(menuPilihan);
                jumlahDipesan.add(qty);
                System.out.println("...'" + menuPilihan.getNama() + " x" + qty + "' ditambahkan...");

            } catch (NumberFormatException e) {
                // Ini jika user input teks selain 'selesai'
                System.out.println("Peringatan: Input tidak valid. Masukkan nomor menu atau 'selesai'.");
            }
        }
        
        // 2. Menghitung Total Biaya
        int totalKeseluruhan = 0;
        // Struktur Pengulangan (for) untuk menghitung total
        for (int i = 0; i < itemDipesan.size(); i++) {
            totalKeseluruhan += itemDipesan.get(i).getHarga() * jumlahDipesan.get(i);
        }

        // 3. Menghitung Biaya Lainnya
        double pajak = totalKeseluruhan * 0.10; // Pajak 10%
        int biayaPelayanan = 20000;
        double diskon = 0;
        int bogoDiscount = 0;
        String bogoMenuNama = "";

        // Struktur Keputusan (if) untuk diskon 10%
        if (totalKeseluruhan > 100000) {
            diskon = totalKeseluruhan * 0.10;
        }

        // Struktur Keputusan (if) untuk penawaran BOGO
        if (totalKeseluruhan > 50000) {
            // Struktur Pengulangan (for-each) untuk mencari minuman pertama
            for (Menu item : itemDipesan) {
                if (item.getKategori().equals("Minuman")) {
                    bogoDiscount = item.getHarga(); // Ambil harga minuman pertama
                    bogoMenuNama = item.getNama();
                    break; // Hentikan loop setelah menemukan
                }
            }
        }

        // Hitung Total Akhir
        double totalAkhir = totalKeseluruhan + pajak + biayaPelayanan - diskon - bogoDiscount;

        // 4. Cetak Struk
        cetakStruk(itemDipesan, jumlahDipesan, totalKeseluruhan, pajak, biayaPelayanan, diskon, bogoDiscount, bogoMenuNama, totalAkhir);
    }

    private static void cetakStruk(ArrayList<Menu> item, ArrayList<Integer> qty,
                                   int total, double pajak, int servis, double diskon,
                                   int bogo, String bogoNama, double totalAkhir) {
        System.out.println("");
        System.out.println("=============================================");
        System.out.println("                         STRUK PEMBAYARAN - JIN HIT                  ");
        System.out.println("=============================================");
        System.out.println("");
        System.out.println("RINCIAN PESANAN :");
        System.out.println("");

        // Struktur Pengulangan (for) untuk menampilkan semua item pesanan
        for (int i = 0; i < item.size(); i++) {
            Menu m = item.get(i);
            int q = qty.get(i);
            int subtotal = m.getHarga() * q;
            System.out.printf("%-15s x%d \t = Rp %,d\n", m.getNama(), q, subtotal);
        }

        System.out.println("---------------------------------------------------------");
        System.out.printf("SUBTOTAL               \t = Rp %,d\n", total);
        System.out.printf("Pajak (10%%)             \t = Rp %,.0f\n", pajak);
        System.out.printf("Biaya Pelayanan        \t = Rp %,d\n", servis);

        // Struktur Keputusan (if-else if / nested if) untuk promo
        if (diskon > 0) {
            System.out.printf("Diskon (10%% > 100rb)   \t = -Rp %,.0f\n", diskon);
        }
        
        if (bogo > 0) {
            System.out.printf("Promo BOGO (%s) \t = -Rp %,d\n", bogoNama, bogo);
        }

        System.out.println("----------------------------------------------------------");
        System.out.printf("TOTAL PEMBAYARAN       \t = Rp %,.0f\n", totalAkhir);
        System.out.println("=============================================");
        System.out.println("...Tekan Enter untuk kembali ke menu utama...");
        input.nextLine(); // Menjeda layar
    }

    // --- 4. METHOD ALUR ADMIN (Manajemen) ---
    private static void prosesManajemenMenu() {
        int pilihan = -1;
        // Struktur Pengulangan (do-while) untuk sub-menu manajemen
        do {
            System.out.println("_____________________________________________________________________________");
            System.out.println("\n             --- MANAJEMEN MENU RESTORAN JINHIT ---                         ");
            System.out.println("");
            System.out.println("1. Tambah Menu Baru");
            System.out.println("2. Ubah Harga Menu");
            System.out.println("3. Hapus Menu");
            System.out.println("0. Kembali ke Menu Utama");
            System.out.print("Masukkan pilihan Anda: ");

            try {
                pilihan = Integer.parseInt(input.nextLine());

                // Struktur Keputusan (Switch)
                switch (pilihan) {
                    case 1:
                        tambahMenu();
                        break;
                    case 2:
                        ubahMenu();
                        break;
                    case 3:
                        hapusMenu();
                        break;
                    case 0:
                        tampilkanMenuUtama();
                        System.out.println("...Kembali ke menu utama...");
                        break;
                    default:
                        System.out.println("Peringatan: Pilihan tidak valid.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Peringatan: Input harus berupa angka!");
                pilihan = -1;
            }

        } while (pilihan != 0);
        System.out.println("_____________________________________________________________________________");
    }

    private static void tambahMenu() {
        System.out.println("_____________________________________________________________________________");
        System.out.println("\n                     --- TAMBAH MENU BARU ---                         ");
        System.out.println("");
        String nama, kategori;
        int harga;

        // Validasi Nama
        do {
            System.out.print("Masukkan Nama Menu: ");
            nama = input.nextLine();
            if (nama.isEmpty()) {
                System.out.println("Peringatan: Nama tidak boleh kosong.");
            }
        } while (nama.isEmpty());

        // Validasi Harga
        while (true) {
            try {
                System.out.print("Masukkan Harga Menu (angka): ");
                harga = Integer.parseInt(input.nextLine());
                if (harga <= 0) {
                    System.out.println("Peringatan: Harga harus lebih dari 0.");
                } else {
                    break; // Harga valid, keluar loop
                }
            } catch (NumberFormatException e) {
                System.out.println("Peringatan: Harga harus berupa angka.");
            }
        }

        // Validasi Kategori
        do {
            System.out.print("Masukkan Kategori ('Makanan' / 'Minuman'): ");
            kategori = input.nextLine();
            if (!kategori.equalsIgnoreCase("Makanan") && !kategori.equalsIgnoreCase("Minuman")) {
                System.out.println("Peringatan: Kategori harus 'Makanan' atau 'Minuman'.");
            }
        } while (!kategori.equalsIgnoreCase("Makanan") && !kategori.equalsIgnoreCase("Minuman"));

        // Konfirmasi (Struktur Keputusan if)
        System.out.print("Anda yakin ingin menambah '" + nama + "'? (Ya/Tidak): ");
        String konfirmasi = input.nextLine();

        if (konfirmasi.equalsIgnoreCase("Ya")) {
            // Menambah objek Menu baru ke ArrayList
            daftarMenu.add(new Menu(nama, harga, kategori));
            System.out.println("Sukses: Menu '" + nama + "' berhasil ditambahkan.");
        } else {
            System.out.println("...Penambahan menu dibatalkan...");
        }
    }

    private static void ubahMenu() {
        System.out.println("_____________________________________________________________________________");
        System.out.println("\n                     --- UBAH HARGA MENU ---                         ");
        System.out.println("");
        if (daftarMenu.isEmpty()) {
            System.out.println("Tidak ada menu untuk diubah.");
            return;
        }
        
        tampilkanDaftarMenu();
        int noMenu = -1;
        Menu menuUbah = null;

        // Validasi Nomor Menu
        while (menuUbah == null) {
            System.out.print("Masukkan nomor menu yang harganya ingin diubah: ");
            try {
                noMenu = Integer.parseInt(input.nextLine());
                if (noMenu >= 1 && noMenu <= daftarMenu.size()) {
                    menuUbah = daftarMenu.get(noMenu - 1);
                } else {
                    System.out.println("Peringatan: Nomor menu tidak valid.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Peringatan: Input harus berupa angka.");
            }
        }

        // Validasi Harga Baru
        int hargaBaru = -1;
        while (hargaBaru <= 0) {
            System.out.print("Masukkan harga baru untuk '" + menuUbah.getNama() + "': ");
            try {
                hargaBaru = Integer.parseInt(input.nextLine());
                if (hargaBaru <= 0) {
                    System.out.println("Peringatan: Harga harus lebih dari 0.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Peringatan: Harga harus berupa angka.");
            }
        }

        // Konfirmasi (Struktur Keputusan if-else)
        System.out.print("Anda yakin ingin mengubah harga '" + menuUbah.getNama() + "' menjadi Rp " + hargaBaru + "? (Ya/Tidak): ");
        String konfirmasi = input.nextLine();

        if (konfirmasi.equalsIgnoreCase("Ya")) {
            menuUbah.setHarga(hargaBaru); // Menggunakan method setter
            System.out.println("Sukses: Harga berhasil diubah.");
        } else {
            System.out.println("...Perubahan harga dibatalkan...");
        }
    }

    private static void hapusMenu() {
        System.out.println("_____________________________________________________________________________");
        System.out.println("\n                            --- HAPUS MENU ---                         ");
        System.out.println("");
        if (daftarMenu.isEmpty()) {
            System.out.println("Tidak ada menu untuk dihapus.");
            return;
        }

        tampilkanDaftarMenu();
        int noMenu = -1;
        Menu menuHapus = null;

        // Validasi Nomor Menu
        while (menuHapus == null) {
            System.out.print("Masukkan nomor menu yang ingin dihapus: ");
            try {
                noMenu = Integer.parseInt(input.nextLine());
                if (noMenu >= 1 && noMenu <= daftarMenu.size()) {
                    menuHapus = daftarMenu.get(noMenu - 1);
                } else {
                    System.out.println("Peringatan: Nomor menu tidak valid.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Peringatan: Input harus berupa angka.");
            }
        }
        
        // Konfirmasi (Struktur Keputusan if-else)
        System.out.print("Anda yakin ingin menghapus '" + menuHapus.getNama() + "' dari daftar? (Ya/Tidak): ");
        String konfirmasi = input.nextLine();

        if (konfirmasi.equalsIgnoreCase("Ya")) {
            daftarMenu.remove(menuHapus); // Menghapus objek dari ArrayList
            System.out.println("Sukses: Menu berhasil dihapus.");
        } else {
            System.out.println("...Penghapusan menu dibatalkan...");
        }
    }
}