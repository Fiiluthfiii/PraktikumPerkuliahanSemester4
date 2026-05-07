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

public class Percobaan1 {
    public static void main(String[] args) {
        Kucing k = new Kucing();
        Anjing a = new Anjing();
        Burung b = new Burung();

        k.suara();
        a.suara();
        b.suara();
    }
}