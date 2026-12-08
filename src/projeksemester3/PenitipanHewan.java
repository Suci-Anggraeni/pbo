import java.util.Scanner;
public class PenitipanHewan {

    private String pemilik;
    private String hewan;
    private String namaJenis;
    private int hari;
    private double tarif;
    private boolean grooming;
    
    private static final double BIAYA_GROOMING = 40000;
    private static final double PERSEN_DISKON = 0.10;
    private static final int BATAS_HARI_DISKON = 5;
 
    public PenitipanHewan(string pemilik, string hewan, int jenis, int hari, boolean grooming);
    public String getPemilik() {
        return pemilik;
    }

    public String getHewan() {
        return hewan;
    }

    public String getNamaJenis() {
        return namaJenis;
    }

    public double getTarif() {
        return tarif;
    }

    public int getHari() {
        return hari;
    }

    public boolean isGrooming() {
        return grooming;
    }

    public double getBiayaGrooming() {
        return grooming ? BIAYA_GROOMING : 0;
    }

    public void setPemilik(String pemilik) {
        if (pemilik == null || pemilik.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama pemilik tidak boleh kosong.");
        }
        this.pemilik = pemilik;
    }

    public void setHewan(String hewan) {
        if (hewan == null || hewan.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama hewan tidak boleh kosong.");
        }
        this.hewan = hewan;
    }

    public void setJenis(int jenis) {
        switch (jenis) {
            case 1:
                this.namaJenis = "Kucing";
                this.tarif = 40000;
                break;
            case 2:
                this.namaJenis = "Anjing";
                this.tarif = 60000;
                break;
            case 3:
                this.namaJenis = "Kelinci";
                this.tarif = 30000;
                break;
            default:
                throw new IllegalArgumentException("Jenis hewan tidak valid.");
        }
    }

    public void setHari(int hari) {
        if (hari <= 0) {
            throw new IllegalArgumentException("Lama inap harus lebih dari 0 hari.");
        }
        this.hari = hari;
    }

    public void setGrooming(boolean grooming) {
        this.grooming = grooming;
    }

    public double hitungSubtotal() {
        return tarif * hari;
    }

    public double hitungDiskon() {
        if (hari > BATAS_HARI_DISKON) {
            return hitungSubtotal() * PERSEN_DISKON;
        }
        return 0;
    }

    public double hitungTotal() {
        return (hitungSubtotal() - hitungDiskon()) + getBiayaGrooming();
    }

    public void cetakStruk() {
        System.out.println();
        System.out.println("=========================================");
        System.out.println("           STRUK PENITIPAN HEWAN");
        System.out.println("=========================================");
        System.out.println("Nama Pemilik    : " + pemilik);
        System.out.println("Nama Hewan      : " + hewan);
        System.out.println("Jenis Hewan     : " + namaJenis);
        System.out.println("Lama Inap       : " + hari + " Hari");
        System.out.printf("Tarif per Hari  : Rp %,.0f%n", tarif);
        System.out.printf("Subtotal        : Rp %,.0f%n", hitungSubtotal());
        System.out.printf("Diskon          : Rp %,.0f%n", hitungDiskon());
        System.out.printf("Biaya Grooming  : Rp %,.0f%n", getBiayaGrooming());
        System.out.println("-----------------------------------------");
        System.out.printf("TOTAL BAYAR     : Rp %,.0f%n", hitungTotal());
        System.out.println("=========================================");
        System.out.println("Terima kasih telah menggunakan Pet Care!");
    }

}



















