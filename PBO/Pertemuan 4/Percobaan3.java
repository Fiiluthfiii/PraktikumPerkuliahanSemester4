class Anjing extends Hewan { 
    String jenisGolongan; 

    void menggonggong() {
        System.out.println(nama + " sedang menggonggong."); 
    }

    void bermain() {
        System.out.println(nama + " sedang bermain bola."); 
    }
}

// Demo Percobaan 3
class Percobaan3 {
    public static void main(String[] args) {
        Anjing a1 = new Anjing();
        a1.nama = "Wilson";
        a1.umur = 3;
        a1.jenisGolongan = "Anjing Penjaga";

        System.out.println("Nama Anjing: " + a1.nama);
        System.out.println("Umur: " + a1.umur + " tahun");
        System.out.println("Jenis: " + a1.jenisGolongan);

        a1.makan();
        a1.tidur();
        a1.menggonggong();
        a1.bermain();
    }
}