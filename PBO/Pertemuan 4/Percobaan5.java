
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


class Percobaan5 {
    public static void main(String[] args) {
        GoldenRetriever g1 = new GoldenRetriever("Max", 4, "Anjing Pemburu"); 
        System.out.println("Nama : " + g1.nama);
        System.out.println("Umur : " + g1.umur + " tahun");

        g1.makan();       
        g1.menggonggong();
        g1.berenang();    
        g1.mengambil();  
    }
}