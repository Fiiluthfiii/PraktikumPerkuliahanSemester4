class Hewan {
    String nama;

    Hewan(String nama) {
        this.nama = nama;
    }

    void suara() {
        System.out.println("Hewan bersuara");
    }

    String getJenis() {
        return "Hewan";
    }
}

class Kucing extends Hewan {

    Kucing(String nama) {
        super(nama);
    }

    void suara() {
        System.out.println("Mengeong");
    }

    String getJenis() {
        return "Kucing";
    }
}

class Anjing extends Hewan {

    Anjing(String nama) {
        super(nama);
    }

    void suara() {
        System.out.println("Menggonggong");
    }

    String getJenis() {
        return "Anjing";
    }
}

class Burung extends Hewan {

    Burung(String nama) {
        super(nama);
    }

    void suara() {
        System.out.println("Berkicau");
    }

    String getJenis() {
        return "Burung";
    }
}

public class Percobaan5 {
    public static void main(String[] args) {

        Hewan[] daftarHewan = {
            new Kucing("Milo"),
            new Anjing("Buddy"),
            new Burung("Rio"),
            new Kucing("Kitty"),
            new Anjing("Doggy")
        };

        for (Hewan h : daftarHewan) {
            System.out.print("Nama: " + h.nama + " | ");
            System.out.print("Jenis: " + h.getJenis() + " | ");
            System.out.print("Suara: ");
            h.suara();
        }
    }
}