/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package restoranapp;

/**
 * @author dzikr
 */
public class Menu {
//ATRIBUT UNTUK SETIAP MENU
    String nama;
    int harga;
    String kategori;
    
/**
 * CONTRUKTOR UNTUK MEMBUAT OBJEK MENU BARU
 * @param nama Nama menu (Contoh: "Nasi Padang")
 * @param harga Harga menu (Contoh: 15000)
 * @param kategori Kategori menu (Contoh: "Makanan")
 */

    public Menu(String nama,  int harga, String kategori) {
        this.nama = nama;
        this.harga = harga;
        this.kategori = kategori;
    }
}
