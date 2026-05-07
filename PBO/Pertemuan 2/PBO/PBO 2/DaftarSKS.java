class Matakuliah{ 
    String namaMK; 
    int sks;
    
    Matakuliah (String namaMK, int sks){ 
        this.namaMK = namaMK; 
        this.sks = sks; 
    } 

    void tampilkanData(){ 
        System.out.println("Mata Kuliah : " + namaMK); 
        System.out.println("SKS         : " + sks);        
        System.out.println(); 
    } 
} 

public class DaftarSKS { 
    public static void main(String[] args) { 
        Matakuliah mk1 = new Matakuliah("Belajar Memahami Perempuan", 3); 
        Matakuliah mk2 = new Matakuliah("Bagaimana cara jadi kaya", 3); 

        mk1.tampilkanData(); 
        mk2.tampilkanData(); 
    } 
}
