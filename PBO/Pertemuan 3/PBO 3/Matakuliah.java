public class Matakuliah {
    private String matakuliah;
    private int sks;

    // setter
    public void setMatakuliah(String matakuliah) {
        this.matakuliah = matakuliah;
    }

    public void setSks(int sks) {
        this.sks = sks;
    }

    // getter
    public String getMatakuliah() {
        return matakuliah;
    }

    public int getSks() {
        return sks;
    }

    // method tampil data
    void tampilkanData() {
        System.out.println("SKS         : " + sks);
        System.out.println("Mata Kuliah : " + matakuliah);
        System.out.println("===================================================");
    }
}