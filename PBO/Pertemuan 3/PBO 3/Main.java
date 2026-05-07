public class Main {
    public static void main(String[] args) {

        // Mahasiswa
        Mahasiswa mhs1 = new Mahasiswa("Yanto Sulisto", "987654");
        mhs1.setProdi("Matematika");
        mhs1.setSemester(5);
        Mahasiswa mhs2 = new Mahasiswa("Kasino Indro", "76553366");
        mhs2.setProdi("Teknik Geomatika");
        mhs2.setSemester(8);
        Mahasiswa mhs3 = new Mahasiswa("Babon Santoso", "725346788");
        mhs3.setProdi("DKV");
        mhs3.setSemester(2);

        Matakuliah mk1 = new Matakuliah();
        mk1.setMatakuliah("Perhitungan Numerik");
        mk1.setSks(4);
        Matakuliah mk2 = new Matakuliah();
        mk2.setMatakuliah("Elemen Tanah");
        mk2.setSks(4);
        Matakuliah mk3 = new Matakuliah();
        mk3.setMatakuliah("Menggambar Dengan Api");
        mk3.setSks(2);

        mhs1.tampilkanData();
        mk1.tampilkanData();
        mhs2.tampilkanData();
        mk2.tampilkanData();
        mhs3.tampilkanData();
        mk3.tampilkanData();
    }
}