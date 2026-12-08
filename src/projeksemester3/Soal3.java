import java.util.Scanner;

public class Soal3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== INPUT DATA BARANG ===");
        System.out.print("Masukkan Kode Barang : ");
        String kode = scanner.nextLine();
        
        System.out.print("Masukkan Nama Barang : ");
        String nama = scanner.nextLine();
        
        System.out.print("Masukkan Harga Barang: ");
        double harga = scanner.nextDouble();
        
        System.out.print("Masukkan Stok Awal   : ");
        int stok = scanner.nextInt();

        Barang barang = new Barang(kode, nama, harga, stok);

        int pilihan = 0;
        
        do {
            System.out.println("\n=== MENU TOKO ===");
            System.out.println("1. Tampilkan Barang");
            System.out.println("2. Tambah Stok");
            System.out.println("3. Beli Barang");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu: ");
            
            pilihan = scanner.nextInt();

            switch (pilihan) {
                case 1:
                    barang.tampilkanInfo();
                    break;
                case 2:
                    System.out.print("Masukkan jumlah stok yang ingin ditambahkan: ");
                    int jumlahTambah = scanner.nextInt();
                    barang.tambahStok(jumlahTambah);
                    break;
                case 3:
                    System.out.print("Masukkan jumlah barang yang ingin dibeli: ");
                    int jumlahBeli = scanner.nextInt();
                    barang.jualBarang(jumlahBeli);
                    break;
                case 4:
                    System.out.println("Terima kasih telah menggunakan program transaksi.");
                    break;
                default:
                    System.out.println("Pilihan menu tidak valid!");
            }
        } while (pilihan != 4);

        scanner.close();
    }
}