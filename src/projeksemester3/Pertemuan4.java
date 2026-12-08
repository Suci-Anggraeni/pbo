import java.util.Scanner;

public class Pertemuan4 {
    
    static double total(double harga, double jumlah) {
        return harga * jumlah;
    }

    public static void main(String [] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Harga : ");
        double harga = input.nextDouble();

        System.out.print("Jumlah : ");
        double jumlah = input.nextDouble();

        System.out.print("Member? (y/n): ");
        char member = input.next().charAt(0);

        double bayar = total(harga, jumlah);

        if (member == 'y')
            bayar -= bayar * 25 / 100;

        System.out.println("Total : Rp" + bayar);
    }
}