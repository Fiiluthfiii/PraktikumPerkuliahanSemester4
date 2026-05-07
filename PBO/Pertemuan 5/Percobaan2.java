class Hewan {
    void suara() {
        System.out.println("Hewan bersuara");
    }
}

class Kucing extends Hewan {
    void suara() {
        System.out.println("Kucing mengeong");
    }
}

class Anjing extends Hewan {
    void suara() {
        System.out.println("Anjing menggonggong");
    }
}

class Burung extends Hewan {
    void suara() {
        System.out.println("Burung berkicau");
    }
}

public class Percobaan2 {
    public static void main(String[] args) {

        Hewan[] daftarHewan = {
            new Kucing(),
            new Kucing(),
            new Anjing(),
            new Anjing(),
            new Burung()
        };

        for (Hewan h : daftarHewan) {
            h.suara();
        }
    }
}