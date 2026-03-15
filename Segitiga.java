public class Segitiga extends BangunDatar {
    double alas;
    double tinggi;
    Segitiga(double alas, double tinggi) {
        this.alas = alas;
        this.tinggi = tinggi;
    }
    double luas() {
        return 0.5 * alas * tinggi;
    }
    double keliling() {
        return alas + tinggi + Math.sqrt((alas * alas) + (tinggi * tinggi));
    }
    public static void main(String[] args) {
        Segitiga s3 = new Segitiga(6, 8);
        System.out.println("Luas Segitiga: " + s3.luas());
        System.out.println("Keliling Segitiga: " + s3.keliling());
    }
}