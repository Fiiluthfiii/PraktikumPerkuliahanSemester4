class BiodataMhs { 
    String nama; 
    String nim; 
    String prodi; 

    void tampilkanData(){ 
        System.out.println("Nama    : " + nama); 
        System.out.println("NIM     : " + nim); 
        System.out.println("Prodi   : " + prodi); 
    }

} 

public class BiodataMahasiswa { 
    public static void main(String[] args) { 
        BiodataMhs mahasiswa1 = new BiodataMhs(); 

        mahasiswa1.nama = "Dimas Zhafran Adiwiyoto"; 
        mahasiswa1.nim = "124140029"; 
        mahasiswa1.prodi = "Teknik Informatika"; 

       mahasiswa1.tampilkanData();
    }
}

