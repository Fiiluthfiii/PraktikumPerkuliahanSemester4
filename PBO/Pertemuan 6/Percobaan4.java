abstract class Hewan {
    String nama;
    int umur;

    Hewan(String nama, int umur) {
        this.nama = nama;
        this.umur = umur;
    }

    abstract void suara();

    void tampilInfo() {
        System.out.println("Nama : " + nama);
        System.out.println("Umur : " + umur + " tahun");
    }
}

interface Terbang {
    void terbang();
}

class Kucing extends Hewan {
    Kucing(String nama, int umur) {
        super(nama, umur);
    }

    @Override
    void suara() {
        System.out.println(nama + " mengeong: Meongmeong");
    }
}

class Anjing extends Hewan {
    Anjing(String nama, int umur) {
        super(nama, umur);
    }

    @Override
    void suara() {
        System.out.println(nama + " menggonggong: Gukgukgukkkk");
    }
}

class Burung extends Hewan implements Terbang {
    Burung(String nama, int umur) {
        super(nama, umur);
    }

    @Override
    void suara() {
        System.out.println(nama + " berkicau: Cuitcuit");
    }

    @Override
    public void terbang() {
        System.out.println(nama + " terbang dengan mengepakkan sayapppp");
    }
}

public class Percobaan4 {
    public static void main(String[] args) {

        Hewan[] daftarHewan = {
            new Kucing("Dimas", 2),
            new Anjing("Japran", 3),
            new Burung("Kiyay", 1),
            new Kucing("Hanip", 1),
            new Burung("Cornel", 2)
        };

        for (Hewan h : daftarHewan) {
            h.tampilInfo();
            h.suara();

            if (h instanceof Terbang) {
                ((Terbang) h).terbang();
            }

            System.out.println("-------------------");
        }
    }
}