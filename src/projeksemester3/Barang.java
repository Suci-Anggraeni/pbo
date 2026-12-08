import java.untill.Scanner;
public class Barang {
    private String kodeBarang;
    private String namaBarang;
    private double harga;
    private int stok;

   
    public Barang(String kodeBarang, String namaBarang, double harga, int stok) {
        this.kodeBarang = kodeBarang;
        this.namaBarang = namaBarang;
        this.harga = (harga > 0) ? harga : 0;
        this.stok = (stok >= 0) ? stok : 0;
    }

    public String getKodeBarang() {
        return kodeBarang;
    }

    public String getNamaBarang() {
        return namaBarang;
    }

    public double getHarga() {
        return harga;
    }

    public int getStok() {
        return stok;
    }

    public void tambahStok(int jumlah) {
        if (jumlah > 0) {
            this.stok += jumlah;
            System.out.println("Berhasil menambah stok. Stok sekarang: " + this.stok);
        } else {
            System.out.println("Jumlah penambahan stok harus lebih dari 0!");
        }
    }

    public boolean jualBarang(int jumlah) {
        // Validasi jumlah <= 0
        if (jumlah <= 0) {
            System.out.println("Jumlah pembelian harus lebih dari 0!");
            return false;
        }

        if (jumlah > this.stok) {
            System.out.println("Stok tidak mencukupi! Stok tersedia: " + this.stok);
            return false;
        }

        double subtotal = jumlah * this.harga;
        double diskon = 0;

        if (subtotal >= 500000) {
            diskon = subtotal * 0.10;
        }

        double totalBayar = subtotal - diskon;
        
        this.stok -= jumlah;
        
        System.out.println("\n=== STRUK PEMBELIAN ===");
        System.out.println("Nama Barang : " + namaBarang);
        System.out.printf("Harga       : Rp%,.0f\n", harga);
        System.out.println("Jumlah      : " + jumlah);
        System.out.printf("Subtotal    : Rp%,.0f\n", subtotal);
        System.out.printf("Diskon 10%%  : Rp%,.0f\n", diskon);
        System.out.printf("Total Bayar : Rp%,.0f\n", totalBayar);
        System.out.println("Sisa Stok   : " + stok);
        System.out.println("Transaksi berhasil!");

        return true;
    }

    public void tampilkanInfo() {
        System.out.println("\n=== DATA BARANG ===");
        System.out.println("Kode Barang : " + kodeBarang);
        System.out.println("Nama Barang : " + namaBarang);
        System.out.printf("Harga       : Rp%,.0f\n", harga);
        System.out.println("Stok        : " + stok);
    }
}





























//public class Barang {
//    // Atribut private sesuai konsep Encapsulation
//    private String kodeBarang;
//    private String namaBarang;
//    private double harga;
//    private int stok;
//
//    // Constructor dengan validasi harga > 0 dan stok awal tidak negatif
//    public Barang(String kodeBarang, String namaBarang, double harga, int stok) {
//        this.kodeBarang = kodeBarang;
//        this.namaBarang = namaBarang;
//        this.harga = (harga > 0) ? harga : 0;
//        this.stok = (stok >= 0) ? stok : 0;
//    }
//
//    // Getter untuk membaca data barang
//    public String getKodeBarang() {
//        return kodeBarang;
//    }
//
//    public String getNamaBarang() {
//        return namaBarang;
//    }
//
//    public double getHarga() {
//        return harga;
//    }
//
//    public int getStok() {
//        return stok;
//    }
//
//    // Method untuk menambah stok (validasi jumlah > 0)
//    public void tambahStok(int jumlah) {
//        if (jumlah > 0) {
//            this.stok += jumlah;
//            System.out.println("Berhasil menambah stok. Stok sekarang: " + this.stok);
//        } else {
//            System.out.println("Jumlah penambahan stok harus lebih dari 0!");
//        }
//    }
//
//    // Method untuk transaksi penjualan barang
//    public boolean jualBarang(int jumlah) {
//        // Validasi jumlah <= 0
//        if (jumlah <= 0) {
//            System.out.println("Jumlah pembelian harus lebih dari 0!");
//            return false;
//        }
//
//        // Validasi stok tidak mencukupi
//        if (jumlah > this.stok) {
//            System.out.println("Stok tidak mencukupi! Stok tersedia: " + this.stok);
//            return false;
//        }
//
//        // Hitung Subtotal dan Diskon (10% jika subtotal >= Rp500.000)
//        double subtotal = jumlah * this.harga;
//        double diskon = 0;
//
//        if (subtotal >= 500000) {
//            diskon = subtotal * 0.10;
//        }
//
//        double totalBayar = subtotal - diskon;
//        
//        // Update stok
//        this.stok -= jumlah;
//
//        // Cetak Struk Pembelian sesuai contoh output
//        System.out.println("\n=== STRUK PEMBELIAN ===");
//        System.out.println("Nama Barang : " + namaBarang);
//        System.out.printf("Harga       : Rp%,.0f\n", harga);
//        System.out.println("Jumlah      : " + jumlah);
//        System.out.printf("Subtotal    : Rp%,.0f\n", subtotal);
//        System.out.printf("Diskon 10%%  : Rp%,.0f\n", diskon);
//        System.out.printf("Total Bayar : Rp%,.0f\n", totalBayar);
//        System.out.println("Sisa Stok   : " + stok);
//        System.out.println("Transaksi berhasil!");
//
//        return true;
//    }
//
//    // Method untuk menampilkan detail data barang
//    public void tampilkanInfo() {
//        System.out.println("\n=== DATA BARANG ===");
//        System.out.println("Kode Barang : " + kodeBarang);
//        System.out.println("Nama Barang : " + namaBarang);
//        System.out.printf("Harga       : Rp%,.0f\n", harga);
//        System.out.println("Stok        : " + stok);
//    }
//}
//
//
//
//
//
//
//
//
//
//
//
//
