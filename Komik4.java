/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan10;

/**
 *
 * @author adeli
 */
public class Komik4 extends Produk4{
    private int jumlahHalaman;

    public Komik4(String judul, String penulis, int jumlahHalaman) {
        super(judul, penulis);
        this.jumlahHalaman = jumlahHalaman;
    }

    @Override
    public String getInfoProduk() {
        return "Judul: " + judul +
               ", Penulis: " + penulis +
               ", Jumlah Halaman: " + jumlahHalaman;
    }
}
