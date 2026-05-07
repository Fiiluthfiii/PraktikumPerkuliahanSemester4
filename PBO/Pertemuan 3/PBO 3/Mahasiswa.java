public class Mahasiswa {
    String nama;
    String nim;
    private String prodi;
    private int semester;

    // constructor
    public Mahasiswa(String nama, String nim) {
        this.nama = nama;
        this.nim = nim;
    }

    // setter
    public void setProdi(String prodi) {
        this.prodi = prodi;
    }

    public void setSemester(int semester) {
        if (semester >= 1) {
            this.semester = semester;
        } else {
            System.out.println("Semester gak boleh di bawah 1");
        }
    }

    // getter
    public String getProdi() {
        return prodi;
    }

    public int getSemester() {
        return semester;
    }

    // method tampil data
    void tampilkanData() {
        System.out.println("Nama        : " + nama);
        System.out.println("NIM         : " + nim);
        System.out.println("Semester    : " + semester);
        System.out.println("Prodi       : " + prodi);
    }
}