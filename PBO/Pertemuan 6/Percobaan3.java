abstract class Hewan {
    String nama;

    Hewan(String nama) {
        this.nama = nama;
    }

    abstract void suara();
}

interface Terbang {
    void terbang();
}

class Burung extends Hewan implements Terbang {

    Burung(String nama) {
        super(nama);
    }

    @Override
    void suara() {
        System.out.println(nama + " berkicau: Cuitcuit");
    }

    @Override
    public void terbang() {
        System.out.println(nama + " terbang dengan mengepakkan sayap");
    }
}

class Kucing extends Hewan {

    Kucing(String nama) {
        super(nama);
    }

    @Override
    void suara() {
        System.out.println(nama + " mengeong: Meongmeong");
    }
}

public class Percobaan3 {
    public static void main(String[] args) {
        Hewan h1 = new Burung("Japran");
        Hewan h2 = new Kucing("Kiyay");

        h1.suara();
        if (h1 instanceof Terbang) {
            ((Terbang) h1).terbang();
        }

        h2.suara();
    }
}