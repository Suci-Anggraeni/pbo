public class Soal1 {
    public static void main(String[] args) {
        buku buku1 = new buku("Pemrograman Java", "Andi", 2024);
        buku buku2 = new buku("Dasar Pemrograman", "Budi", 2023);

        buku1.tampilkanInfo();
        buku2.tampilkanInfo();
    }
}