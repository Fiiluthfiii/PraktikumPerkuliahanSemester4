abstract class Hewan {
    String nama;

    Hewan(String nama) {
        this.nama = nama;
    }

    abstract void suara();

    void makan() {
        System.out.println(nama + " sedang makan");
    }
}

class Kucing extends Hewan {

    Kucing(String nama) {
        super(nama);
    }

    @Override
    void suara() {
        System.out.println(nama + " mengeong: Meong");
    }
}

class Anjing extends Hewan {

    Anjing(String nama) {
        super(nama);
    }

    @Override
    void suara() {
        System.out.println(nama + " menggonggong: Gukguk");
    }
}

public class Percobaan1 {
    public static void main(String[] args) {
        Kucing k = new Kucing("Japran");
        Anjing a = new Anjing("Dimas");

        k.makan();
        k.suara();

        a.makan();
        a.suara();
    }
}