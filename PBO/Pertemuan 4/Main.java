class Hewan {
    String nama;
    int umur;

    
    Hewan(String nama, int umur) {
        this.nama = nama;
        this.umur = umur;
    }

    void makan() {
        System.out.println(nama + " sedang makan.");
    }

    void tidur() {
        System.out.println(nama + " sedang tidur."); 
    }
}

class Kucing extends Hewan {
    String ras;

    Kucing(String nama, int umur, String ras) {
        super(nama, umur); 
        this.ras = ras;
    }

    void mengeong() {
        System.out.println(nama + " sedang mengeong.");
    }

    void berburu() {
        System.out.println(nama + " sedang berburu tikus."); 
    }
}

class Anjing extends Hewan {
    String jenisGolongan;

    Anjing(String nama, int umur, String jenisGolongan) {
        super(nama, umur); 
        this.jenisGolongan = jenisGolongan;
    }

    void menggonggong() {
        System.out.println(nama + " sedang menggonggong."); 
    }

    void bermain() {
        System.out.println(nama + " sedang bermain bola."); 
    }
}

class GoldenRetriever extends Anjing {
    
    GoldenRetriever(String nama, int umur, String jenisGolongan) {
        super(nama, umur, jenisGolongan); 
    }

    void berenang() {
        System.out.println(nama + " suka berenang.");
    }

    void mengambil() {
        System.out.println(nama + " sedang mengambil bola."); 
    }
}

public class Main {
    public static void main(String[] args) {
        System.out.println("=== KUCING ===");
        Kucing k1 = new Kucing("Milo", 2, "Persia"); 
        System.out.println("Nama: " + k1.nama + " | Ras: " + k1.ras);
        k1.makan();    
        k1.mengeong(); 
        
        System.out.println("\n=== ANJING ===");
        Anjing a1 = new Anjing("Wilson", 3, "Anjing Penjaga"); 
        System.out.println("Nama: " + a1.nama + " | Jenis: " + a1.jenisGolongan);
        a1.tidur();       
        a1.menggonggong(); 
        System.out.println("\n=== GOLDEN RETRIEVER ===");
        GoldenRetriever g1 = new GoldenRetriever("Max", 4, "Golden"); 
        System.out.println("Nama: " + g1.nama + " | Umur: " + g1.umur + " tahun");
        
        g1.makan();       
        g1.menggonggong(); 
        g1.berenang();    
        g1.mengambil();   
    }
}