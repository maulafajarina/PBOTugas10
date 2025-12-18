
package Pertemuan10;

public class Main1 {
    public static void main(String[] args) {
        Bentuk b1 = new PersegiPanjang(5, 4);
        Bentuk b2 = new BujurSangkar(4);
        Bentuk b3 = new Segitiga(6, 3);
        Bentuk b4 = new Lingkaran(7);

        System.out.println("Luas Persegi Panjang: " + b1.luas());
        System.out.println("Luas Bujur Sangkar : " + b2.luas());
        System.out.println("Luas Segitiga      : " + b3.luas());
        System.out.println("Luas Lingkaran     : " + b4.luas());
    }
    }

