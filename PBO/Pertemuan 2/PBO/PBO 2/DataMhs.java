class Mahasiswa{ 
    String nama; 
    String nim; 
    String prodi; 

    Mahasiswa(String nama, String nim, String prodi){ 
        this.nama = nama; 
        this.nim = nim; 
        this.prodi = prodi; 
    } 

    void tampilkanData(){ 
        System.out.println("Nama    : " + nama); 
        System.out.println("NIM     : " + nim); 
        System.out.println("Prodi   : " + prodi); 
 
    } 
}  

public class DataMhs { 
    public static void main(String[] args) { 

        Mahasiswa mahasiswa1 = new Mahasiswa("Nurul","124140021", "Teknik Informatika"); 
        Mahasiswa mahasiswa2 = new Mahasiswa("Kiki","124140222", "Teknik Informatika"); 
        Mahasiswa mahasiswa3 = new Mahasiswa("kaka","1241400333", "Teknik Informatika");

        mahasiswa1.tampilkanData(); 
        mahasiswa2.tampilkanData(); 
        mahasiswa3.tampilkanData(); 
    } 
} 
