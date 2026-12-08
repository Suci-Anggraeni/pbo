import java.util.Scanner;

class BangunDatarDasar {
    String namaBangun;
    String warna;

    void tampilInfo() {
        System.out.println("Bangun: " + namaBangun + " | Warna: " + warna);
    }
}

class Persegi extends BangunDatarDasar {
    double sisi;

    void hitungLuas() {
        System.out.println("Luas Persegi: " + (sisi * sisi));
    }
}

class Segitiga extends BangunDatarDasar {
    double alas, tinggi;

    void hitungLuas() {
        System.out.println("Luas Segitiga: " + (0.5 * alas * tinggi));
    }
}

public class BangunDatar {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Persegi p = new Persegi();
        System.out.println("=== PERSEGI ===");
        p.namaBangun = "Persegi";
        System.out.print("Masukkan warna: ");
        p.warna = input.nextLine();
        System.out.print("Masukkan sisi: ");
        p.sisi = input.nextDouble();
        p.tampilInfo();
        p.hitungLuas();

        input.nextLine();

        Segitiga s = new Segitiga();
        System.out.println("\n=== SEGITIGA ===");
        s.namaBangun = "Segitiga";
        System.out.print("Masukkan warna: ");
        s.warna = input.nextLine();
        System.out.print("Masukkan alas: ");
        s.alas = input.nextDouble();
        System.out.print("Masukkan tinggi: ");
        s.tinggi = input.nextDouble();
        s.tampilInfo();
        s.hitungLuas();

        input.close();
    }
}
