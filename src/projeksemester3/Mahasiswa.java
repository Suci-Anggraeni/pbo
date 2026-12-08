import java.until.Scanner;

public class Mahasiswa {
    private String nim;
    private String nama;
    private double nilaiTugas;
    private double nilaiUTS;
    private double nilaiUAS;

    public Mahasiswa(String nim, String nama, double nilaiTugas, double nilaiUTS, double nilaiUAS) {
        this.nim = nim;
        this.nama = nama;
        setNilaiTugas(nilaiTugas);
        setNilaiUTS(nilaiUTS);
        setNilaiUAS(nilaiUAS);
    }

    public String getNim() {
        return nim;
    }

    public String getNama() {
        return nama;
    }

    public double getNilaiTugas() {
        return nilaiTugas;
    }

    public void setNilaiTugas(double nilaiTugas) {
        if (nilaiTugas >= 0 && nilaiTugas <= 100) {
            this.nilaiTugas = nilaiTugas;
        } else {
            System.out.println("Nilai Tugas tidak valid Perubahan ditolak.");
        }
    }

    public double getNilaiUTS() {
        return nilaiUTS;
    }

    public void setNilaiUTS(double nilaiUTS) {
        if (nilaiUTS >= 0 && nilaiUTS <= 100) {
            this.nilaiUTS = nilaiUTS;
        } else {
            System.out.println("Nilai UTS tidak valid Perubahan ditolak.");
        }
    }

    public double getNilaiUAS() {
        return nilaiUAS;
    }

    public void setNilaiUAS(double nilaiUAS) {
        if (nilaiUAS >= 0 && nilaiUAS <= 100) {
            this.nilaiUAS = nilaiUAS;
        } else {
            System.out.println("Nilai UAS tidak valid Perubahan ditolak.");
        }
    }

    public double hitungNilaiAkhir() {
        return (nilaiTugas * 0.3) + (nilaiUTS * 0.3) + (nilaiUAS * 0.4);
    }

    public String tentukanStatus() {
        if (hitungNilaiAkhir() >= 60) {
            return "LULUS";
        } else {
            return "TIDAK LULUS";
        }
    }

    public void tampilkanData() {
        System.out.println("=== HASIL PENILAIAN MAHASISWA ===");
        System.out.println("NIM          : " + nim);
        System.out.println("Nama         : " + nama);
        System.out.println("Nilai Tugas  : " + (int) nilaiTugas);
        System.out.println("Nilai UTS    : " + (int) nilaiUTS);
        System.out.println("Nilai UAS    : " + (int) nilaiUAS);
        System.out.printf("Nilai Akhir  : %.2f\n", hitungNilaiAkhir());
        System.out.println("Status       : " + tentukanStatus());
    }
}












    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    



















//public class Mahasiswa {
//    
//    private String nim;
//    private String nama;
//    private double nilaiTugas;
//    private double nilaiUTS;
//    private double nilaiUAS;
//
//    
//    public Mahasiswa(String nim, String nama, double nilaiTugas, double nilaiUTS, double nilaiUAS) {
//        this.nim = nim;
//        this.nama = nama;
//        setNilaiTugas(nilaiTugas);
//        setNilaiUTS(nilaiUTS);
//        setNilaiUAS(nilaiUAS);
//    }
//
//    
//    public String getNim() {
//        return nim;
//    }
//
//    public String getNama() {
//        return nama;
//    }
//
//    public double getNilaiTugas() {
//        return nilaiTugas;
//    }
//
//    public void setNilaiTugas(double nilaiTugas) {
//        if (nilaiTugas >= 0 && nilaiTugas <= 100) {
//            this.nilaiTugas = nilaiTugas;
//        } else {
//            System.out.println("Nilai Tugas tidak valid! Perubahan ditolak.");
//        }
//    }
//
//    public double getNilaiUTS() {
//        return nilaiUTS;
//    }
//
//    public void setNilaiUTS(double nilaiUTS) {
//        if (nilaiUTS >= 0 && nilaiUTS <= 100) {
//            this.nilaiUTS = nilaiUTS;
//        } else {
//            System.out.println("Nilai UTS tidak valid! Perubahan ditolak.");
//        }
//    }
//
//    public double getNilaiUAS() {
//        return nilaiUAS;
//    }
//
//    public void setNilaiUAS(double nilaiUAS) {
//        if (nilaiUAS >= 0 && nilaiUAS <= 100) {
//            this.nilaiUAS = nilaiUAS;
//        } else {
//            System.out.println("Nilai UAS tidak valid! Perubahan ditolak.");
//        }
//    }
//
//    
//    public double hitungNilaiAkhir() {
//        return (nilaiTugas * 0.3) + (nilaiUTS * 0.3) + (nilaiUAS * 0.4);
//    }
//
//    // Method tentukanStatus: LULUS jika Nilai Akhir >= 60
//    public String tentukanStatus() {
//        if (hitungNilaiAkhir() >= 60) {
//            return "LULUS";
//        } else {
//            return "TIDAK LULUS";
//        }
//    }
//
//    
//    public void tampilkanHasil() {
//        System.out.println("=== HASIL PENILAIAN MAHASISWA ===");
//        System.out.println("NIM          : " + nim);
//        System.out.println("Nama         : " + nama);
//        System.out.println("Nilai Tugas  : " + (int) nilaiTugas);
//        System.out.println("Nilai UTS    : " + (int) nilaiUTS);
//        System.out.println("Nilai UAS    : " + (int) nilaiUAS);
//        System.out.printf("Nilai Akhir  : %.2f\n", hitungNilaiAkhir());
//        System.out.println("Status       : " + tentukanStatus());
//    }
//}