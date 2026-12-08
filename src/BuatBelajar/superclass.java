package BuatBelajar;
import PenitipanHewan11.PenitipanHewan;
import java.util.Scanner;

public class superclass {
    public static void main(String [] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("=== PROGRAM PET CARE ===");
        System.out.print("Nama Pemilik: ");
        String pemilik = input.nextLine();
        
        System.out.println("Nama Hewan: ");
        String hewan = input.nextLine();
        
        System.out.println("\n1. Kucing");
        System.out.println("2. Anjing");
        System.out.println("3. Kelinci");
        System.out.print("Pilih Jenis: ");
        int pilihan = nextInt();
        
        PenitipanHewan data;
        
        Switch (pilihan) {
            case 1:
                data = new PenitipanHewanKucing();
                break;
            case 2:
                data = new penitipanHewanAnjing();
                break;
            case 3:
                data = new penitipanHewanKelinci();
                break;
            default:
                System.out.println("Pilihan tidak valid!");
                input.close();
                return;
    }
    System.out.print("Lama penitipan (hari): ");
        int hari = input.nextInt();

        System.out.print("Grooming (1=YA, 2=TIDAK): ");
        int grooming = input.nextInt();

        if (grooming != 1 && grooming != 2) {
            System.out.println("Pilihan tidak valid!");
            input.close();
            return;
        }

        try {
            data.setData(pemilik, hewan, hari, grooming == 1);
            data.cetakStruk();
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        input.close();
    }
}
