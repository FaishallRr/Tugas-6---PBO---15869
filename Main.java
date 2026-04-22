class Hewan {
    void bersuara() {
        System.out.println("Hewan bersuara...");
    }
}

class Kucing extends Hewan {
    @Override
    void bersuara() {
        System.out.println("Meong!");
    }
}

// Class ini untuk menjalankan programnya
public class Main {
    public static void main(String[] args) {
        // Membuat objek dari class induk (Hewan)
        Hewan hewanUmum = new Hewan();
        
        // Membuat objek dari class anak (Kucing)
        Hewan kucingku = new Kucing();

        System.out.println("--- Output Overriding ---");
        hewanUmum.bersuara(); // Hasilnya: Hewan bersuara...
        kucingku.bersuara();  // Hasilnya: Meong! (Ini yang disebut overriding)
    }
}