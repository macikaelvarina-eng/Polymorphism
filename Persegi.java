public class Persegi extends BangunDatar { 
    double sisi;
    Persegi(double sisi) {
        this.sisi = sisi;
    }
    double luas() {
        return sisi * sisi;
    }
    double keliling() {
        return 4 * sisi;
    }
    public static void main(String[] args) {
        Persegi p = new Persegi(5);
        System.out.println("Luas Persegi: " + p.luas());
    }
}