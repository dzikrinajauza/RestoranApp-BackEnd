/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package restoranapp;

/**
 * @author dzikr
 */
public class Menu {
//INI VARIABEL INTANCE YANG DIMILIKI OLEH SETIAP OBJEK MENU
    private String nama;
    private int harga;
    private String kategori;
    
/**
 * CONTRUKTOR UNTUK MEMBUAT OBJEK MENU BARU
 * @param nama      Nama menu (Contoh: "Nasi Padang")
 * @param harga     Harga menu (Contoh: 15000)
 * @param kategori  Kategori menu (Contoh: "Makanan")
 */

    public Menu(String nama,  int harga, String kategori) {
        this.nama = nama; //this adalah keyword untuk merujuk ke atribut instance saat ini
        this.harga = harga;
        this.kategori = kategori;
    }
    
    //METHOD INI UNTUK MENGAMBIL NILAI ATRIBUT (ENCAPSULATION)
    public String getNama() {
        return this.nama;
    }
    
    public int getHarga() {
        return this.harga;
    }
    
    public String getKategori() {
        return this.kategori;
    }
    
    //METHOD UNTUK MENGUBAH NILAI ATRIBUT
    public void setHarga(int harga) {
        this.harga = harga;
    }
}
