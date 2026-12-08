package projeksemester3;
import java.util.Scanner;
public class Projeksemester3 {
    public static double dapatkanTarifPerHari(int pilihanHewan) {
        double tarif = 0.0;
        switch (pilihanHewan) {
            case 1:
                tarif = 40000.0; // Kucing
                break;
            case 2:
                tarif = 60000.0; // Anjing
                break;
            case 3:
                tarif = 30000.0; // Kelinci / Lainnya
                break;
            default:
                tarif = 0.0;
                break;
        }
        return tarif;
    }

    // 2. METHOD: Menhitung potongan diskon jika inap > 5 hari (Control Statement: IF-ELSE)
    public static double hitungDiskon(int lamaHari, double totalAwal) {
        if (lamaHari > 5) {
            return totalAwal * 0.10; // Diskon 10%
        } else {
            return 0.0;
        }
    }

    // 3. METHOD: Menghitung total biaya akhir
    public static double hitungTotalBiaya(double totalAwal, double diskon, double biayaGrooming) {
        return (totalAwal - diskon) + biayaGrooming;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== SISTEM INFORMASI PENITIPAN HEWAN ===");
        
        // --- INPUT DATA PELANGGAN ---
        System.out.print("Masukkan Nama Pemilik : ");
        String namaPemilik = input.nextLine();

        System.out.print("Masukkan Nama Hewan   : ");
        String namaHewan = input.nextLine();

        // --- CONTROL STATEMENT: PILIHAN JENIS HEWAN ---
        System.out.println("\nPilih Jenis Hewan:");
        System.out.println("1. Kucing  (Rp 40.000 / hari)");
        System.out.println("2. Anjing  (Rp 60.000 / hari)");
        System.out.println("3. Kelinci (Rp 30.000 / hari)");
        System.out.print("Pilihan (1-3): ");
        int pilihanHewan = input.nextInt();

        // Mengambil tarif dan nama jenis hewan berbasis pilihan
        double tarifPerHari = dapatkanTarifPerHari(pilihanHewan);
        String jenisHewanStr = "";
        
        if (pilihanHewan == 1) {
            jenisHewanStr = "Kucing";
        } else if (pilihanHewan == 2) {
            jenisHewanStr = "Anjing";
        } else if (pilihanHewan == 3) {
            jenisHewanStr = "Kelinci";
        } else {
            jenisHewanStr = "Tidak Diketahui";
        }

        System.out.print("Masukkan Lama Hari Inap: ");
        int lamaHari = input.nextInt();

        // --- CONTROL STATEMENT: LAYANAN TAMBAHAN GROOMING ---
        System.out.print("Tambah Layanan Grooming/Mandi (+Rp 30.000)? (1 = Ya, 0 = Tidak): ");
        int pilihGrooming = input.nextInt();
        
        double biayaGrooming = 0.0;
        if (pilihGrooming == 1) {
            biayaGrooming = 30000.0;
        }

        // --- PROSES KALKULASI (EKSPRESI & METHOD) ---
        double totalAwal = tarifPerHari * lamaHari;
        double diskon = hitungDiskon(lamaHari, totalAwal);
        double totalAkhir = hitungTotalBiaya(totalAwal, diskon, biayaGrooming);

        // --- OUTPUT CETAK RESI ---
        System.out.println("\n==========================================");
        System.out.println("     RESI PENITIPAN HEWAN 'PET HOTEL'     ");
        System.out.println("==========================================");
        System.out.println("Nama Pemilik   : " + namaPemilik);
        System.out.println("Nama Hewan     : " + namaHewan);
        System.out.println("Jenis Hewan    : " + jenisHewanStr);
        System.out.println("Lama Penitipan : " + lamaHari + " hari");
        System.out.println("Tarif / Hari   : Rp " + tarifPerHari);
        System.out.println("------------------------------------------");
        System.out.println("Subtotal Inap  : Rp " + totalAwal);
        System.out.println("Diskon (>5 hr) : Rp " + diskon);
        System.out.println("Biaya Grooming : Rp " + biayaGrooming);
        System.out.println("------------------------------------------");
        System.out.println("TOTAL BAYAR    : Rp " + totalAkhir);
        System.out.println("==========================================");

        input.close();
    }
}