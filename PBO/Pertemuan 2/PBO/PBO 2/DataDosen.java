class Dosen { 
    String nama; 
    String nidn; 
    String prodi; 

    void tampilkanData(){ 
        System.out.println("Nama: " + nama); 
        System.out.println("NIDN: " + nidn); 
        System.out.println("Prodi: " + prodi); 
    } 
} 

public class DataDosen { 
    public static void main(String[] args) { 
        Dosen dosen1 = new Dosen(); 
        Dosen dosen2 = new Dosen(); 
    
        dosen1.nama = "Yayan Sopyan, S.Kom., M.Gm."; 
        dosen1.nidn = "1212134567"; 
        dosen1.prodi = "Teknik Informatika"; 
        
        dosen2.nama = "Krisna Satya, S.Kom., M.T."; 
        dosen2.nidn = "9898977665"; 
        dosen2.prodi = "Teknik Geomatika"; 

        dosen1.tampilkanData(); 
        System.out.println(); 
        dosen2.tampilkanData(); 
    }
}   