/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan10;

/**
 *
 * @author adeli
 */
public class Main4 {
    public static void main(String[] args) {
        Komik komik = new Komik("Attack on Titan", "Hajime Isayama", 139);
        Games game = new Games("God of War", "Santa Monica Studio", 25);

        System.out.println(komik.getInfoProduk());
        System.out.println(game.getInfoProduk());
    }   
}
