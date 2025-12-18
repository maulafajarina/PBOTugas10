/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan10;

/**
 *
 * @author adeli
 */
public class Komik5 extends Produk5 {
      private int jumlahHalaman;

    public Komik5(String judul, String penulis, int jumlahHalaman) {
        super(judul, penulis);
        this.jumlahHalaman = jumlahHalaman;
    }

    @Override
    public String getInfoProduk() {
        return "Judul: " + getJudul() +
               ", Penulis: " + getPenulis() +
               ", Jumlah Halaman: " + jumlahHalaman;
    }
}
