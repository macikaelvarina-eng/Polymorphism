public class Lingkaran extends BangunDatar {
    double r;
    Lingkaran(double r) {
        this.r = r;
    }
    double luas() {
        return 3.14 * r * r;
    }
    double keliling() {
        return 2 * 3.14 * r;
    }
    public static void main(String[] args) {
        Lingkaran koin = new Lingkaran(10);
        System.out.println("Luas Lingkaran: " + koin.luas());
        System.out.println("Keliling Lingkaran: " + koin.keliling());
    }
}