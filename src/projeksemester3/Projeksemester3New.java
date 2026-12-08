package projeksemester3;

import java.util.Scanner;

public class Projeksemester3New {
    private String pemilik;
    private String hewan;
    private int jenis;
    private int hari;
    private boolean grooming;

    public Projeksemester3New(String pemilik, String hewan, int jenis, int hari, boolean grooming) {
        this.pemilik = pemilik;
        this.hewan = hewan;
        this.jenis = jenis;
        this.hari = hari;
        this.grooming = grooming;
    }

    public String getPemilik() { return pemilik; }
    public void setPemilik(String pemilik) { this.pemilik = pemilik; }

    public String getHewan() { return hewan; }
    public void setHewan(String hewan) { this.hewan = hewan; }

    public int getJenis() { return jenis; }
    public void setJenis(int jenis) { this.jenis = jenis; }

    public int getHari() { return hari; }
    public void setHari(int hari) { this.hari = hari; }

    public boolean isGrooming() { return grooming; }
    public void setGrooming(boolean grooming) { this.grooming = grooming; }


    public String getNamaJenis() {
        switch (jenis) {
            case 1: return "Kucing";
            case 2: return "Anjing";
            case 3: return "Kelinci";
            default: return "Tidak Valid";
        }
    }

    public double getTarifPerHari() {
        switch (jenis) {
            case 1: return 40000;
            case 2: return 60000;
            case 3: return 30000;
            default: return 0;
        }
    }

    public double getBiayaGrooming() {
        return grooming ? 30000 : 0;
    }

    public double hitungSubtotal() {
        return getTarifPerHari() * hari;
    }

    public double hitungDiskon() {
        double subtotal = hitungSubtotal();
        if (hari > 5) {
            return subtotal * 0.10;
        }
        return 0;
    }

    public double hitungTotal() {
        return (hitungSubtotal() - hitungDiskon()) + getBiayaGrooming();
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=========================================");
        System.out.println("   PROGRAM PENITIPAN HEWAN PET CARE");
        System.out.println("=========================================");

        System.out.print("Nama Pemilik : ");
        String pemilik = input.nextLine();

        System.out.print("Nama Hewan   : ");
        String hewan = input.nextLine();

        System.out.print("Pilih Jenis (1.Kucing / 2.Anjing / 3.Kelinci): ");
        int jenis = input.nextInt();

        if (jenis < 1 || jenis > 3) {
            System.out.println("Jenis hewan tidak valid.");
            input.close();
            return;
        }

        System.out.print("Lama Hari Inap: ");
        int hari = input.nextInt();

        if (hari <= 0) {
            System.out.println("Lama inap harus lebih dari 0 hari.");
            input.close();
            return;
        }

        System.out.print("Tambah Grooming? (1=Ya / 0=Tidak): ");
        int groomingOpt = input.nextInt();

        if (groomingOpt != 0 && groomingOpt != 1) {
            System.out.println("Pilihan grooming tidak valid.");
            input.close();
            return;
        }

        boolean isGrooming = (groomingOpt == 1);

 
        Projeksemester3New transaksi = new Projeksemester3New(pemilik, hewan, jenis, hari, isGrooming);

        // Menampilkan Struk
        System.out.println();
        System.out.println("=========================================");
        System.out.println("          STRUK PENITIPAN HEWAN");
        System.out.println("=========================================");
        System.out.println("Nama Pemilik    : " + transaksi.getPemilik());
        System.out.println("Nama Hewan      : " + transaksi.getHewan());
        System.out.println("Jenis Hewan     : " + transaksi.getNamaJenis());
        System.out.println("Lama Inap        : " + transaksi.getHari() + " Hari");
        System.out.printf("Tarif per Hari  : Rp %,.0f%n", transaksi.getTarifPerHari());
        System.out.printf("Subtotal        : Rp %,.0f%n", transaksi.hitungSubtotal());
        System.out.printf("Diskon          : Rp %,.0f%n", transaksi.hitungDiskon());
        System.out.printf("Biaya Grooming  : Rp %,.0f%n", transaksi.getBiayaGrooming());
        System.out.println("-----------------------------------------");
        System.out.printf("TOTAL BAYAR     : Rp %,.0f%n", transaksi.hitungTotal());
        System.out.println("=========================================");
        System.out.println("Terima kasih telah menggunakan Pet Care!");

        input.close();
    }
}