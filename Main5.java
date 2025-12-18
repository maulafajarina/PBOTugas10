/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan10;

/**
 *
 * @author adeli
 */
public class Main5 {
    public static void main(String[] args) {
    Komik komik = new Komik("Bleach", "Tite Kubo", 686);
    Games game = new Games("Software", "Nintendo", 50);

    komik.getJudul("Bleach: Thousand-Year Blood War");
    game.getPenulis("Bandai Namco");

    System.out.println(komik.getInfoProduk());
    System.out.println(game.getInfoProduk());
}
}
