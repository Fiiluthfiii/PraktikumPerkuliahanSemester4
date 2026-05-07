class Hewan {
    String nama;
    int umur;

    Hewan(String nama, int umur) { 
        this.nama = nama; 
        this.umur = umur; 
    }

    void makan() { System.out.println(nama + " sedang makan."); }
    void tidur() { System.out.println(nama + " sedang tidur."); }
}


class Kucing extends Hewan {
    String ras;

    Kucing(String nama, int umur, String ras) {
        super(nama, umur); 
        this.ras = ras;    
    }
}

class Anjing extends Hewan {
    String jenisGolongan;

    Anjing(String nama, int umur, String jenisGolongan) {
        super(nama, umur); 
        this.jenisGolongan = jenisGolongan;
    }
}