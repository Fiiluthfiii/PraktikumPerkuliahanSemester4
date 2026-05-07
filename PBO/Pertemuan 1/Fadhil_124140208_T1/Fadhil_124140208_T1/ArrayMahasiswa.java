public class ArrayMahasiswa { 
    public static void main(String[] args) { 
 
        String[] namaMahasiswa = { 
            "Fadhil Bahana Megantara", 
            "Firman Luthfiansyah", 
            "Atta Muhana", 
            "Celvin Algani", 
            "Duta Akbar" 
        }; 
 
        for (int i = 0; i < namaMahasiswa.length; i++) { 
            System.out.println("Nama mahasiswa ke-" + (i+1) + " : " + namaMahasiswa[i]); 
        } 
    } 
} 