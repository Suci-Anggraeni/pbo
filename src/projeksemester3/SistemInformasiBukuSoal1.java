import java.util.Scanner;


public class SistemInformasiBukuSoal1 {
public class Buku {
    String judul;
    String penulis;
    int tahunTerbit;
    
    Buku(String judul, String penulis, int tahunTerbit) {
        this.judul = judul;
        this.penulis = penulis;
        this.tahunTerbit = tahunTerbit;
    }

    public void tampilkanInfo() {
        System.out.println("Judul        : " + judul);
        System.out.println("Penulis      : " + penulis);
        System.out.println("Tahun Terbit : " + tahunTerbit);
    }
}
