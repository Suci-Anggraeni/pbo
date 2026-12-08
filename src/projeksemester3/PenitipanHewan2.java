package PenitipanHewan;
import java.util.Scanner;

public class PenitipanHewan2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== PROGRAM PET CARE ===");

        System.out.print("Nama Pemilik: ");
        String pemilik = input.nextLine();

        System.out.print("Nama Hewan: ");
        String hewan = input.nextLine();

        System.out.println("\n1. Kucing");
        System.out.println("2. Anjing");
        System.out.println("3. Kelinci");
        System.out.print("Pilih Jenis: ");
        int pilihan = input.nextInt();

        PenitipanHewan data;

        switch (pilihan) {
            case 1:
                data = new PenitipanKucing();
                break;

            case 2:
                data = new PenitipanAnjing();
                break;

            case 3:
                data = new PenitipanKelinci();
                break;

            default:
                System.out.println("Pilihan tidak valid!");
                input.close();
                return;
        }

        System.out.print("Lama Penitipan (hari): ");
        int hari = input.nextInt();

        System.out.print("Grooming (1=Ya, 2=Tidak): ");
        int grooming = input.nextInt();

        if (grooming != 1 && grooming != 2) {
            System.out.println("Pilihan grooming tidak valid!");
            input.close();
            return;
        }

        try {
            data.setData(pemilik, hewan, hari, grooming == 1);

            data.tampilkanLayanan();
            data.cetakStruk();

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        input.close();
    }
}
