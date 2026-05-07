class Hewan {
    void suara() {
        System.out.println("Hewan bersuara");
    }
}

class Kucing extends Hewan {
    void suara() {
        System.out.println("Kucing mengeong");
    }

    void berburu() {
        System.out.println("Kucing sedang berburu");
    }
}

class Anjing extends Hewan {
    void suara() {
        System.out.println("Anjing menggonggong");
    }

    void bermain() {
        System.out.println("Anjing sedang bermain");
    }
}

class Burung extends Hewan {
    void suara() {
        System.out.println("Burung berkicau");
    }

    void terbang() {
        System.out.println("Burung sedang terbang");
    }
}

public class Percobaan3 {
    public static void main(String[] args) {

        Hewan h1 = new Kucing();
        Hewan h2 = new Anjing();
        Hewan h3 = new Burung();

        // polymorphism
        h1.suara();
        h2.suara();
        h3.suara();

        // method khusus (casting)
        ((Kucing) h1).berburu();
        ((Anjing) h2).bermain();
        ((Burung) h3).terbang();
    }
}