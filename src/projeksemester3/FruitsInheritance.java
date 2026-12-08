class Fruits {
    String name = "Buah";

    void displayFruit() {
        System.out.println("Ini adalah buah");
    }
}

class Jeruk extends Fruits {
    String type = "Jeruk";

    void displayJeruk() {
        System.out.println("Jenis Buah: " + type);
    }
}

class JerukKuning extends Jeruk {
    String color = "Kuning";

    void displayJerukKuning() {
        System.out.println("Warna: " + color);
    }
}

public class FruitsInheritance {
    public static void main(String[] args) {

        JerukKuning j = new JerukKuning();

        System.out.println("=== BUAH ===");
        j.displayFruit();
        System.out.println("Nama: " + j.name);
        j.displayJeruk();
        j.displayJerukKuning();
    }
}
