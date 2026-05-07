class Kucing extends Hewan {
    String ras; 

    void mengeong() {
        System.out.println(nama + " sedang mengeong.");  
    }

    void berburu() {
        System.out.println(nama + " sedang berburu tikus."); 
    }
}

class Percobaan2 {
    public static void main(String[] args) {
        Kucing k1 = new Kucing();
        k1.nama = "Milo";
        k1.umur = 2;
        k1.ras = "Persia";

        System.out.println("Nama Kucing: " + k1.nama);
        System.out.println("Umur: " + k1.umur + " tahun");
        System.out.println("Ras: " + k1.ras);

        k1.makan();    
        k1.tidur();    
        k1.mengeong(); 
        k1.berburu();  
    }
}