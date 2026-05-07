class OperasiMatematika {

    int tambah(int a, int b) {
        return a + b;
    }

    int tambah(int a, int b, int c) {
        return a + b + c;
    }

    double tambah(double a, double b) {
        return a + b;
    }
}

public class Percobaan4 {
    public static void main(String[] args) {

        OperasiMatematika op = new OperasiMatematika();

        System.out.println(op.tambah(5, 3));
        System.out.println(op.tambah(5, 3, 2));
        System.out.println(op.tambah(2.5, 3.5));
    }
}