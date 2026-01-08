package BidangDatarApp;

class Segitiga extends BidangDatar {
    private double alas, tinggi, sisiMiring;

    public void setAttributes(double alas, double tinggi, double sisiMiring) {
        this.alas = alas;
        this.tinggi = tinggi;
        this.sisiMiring = sisiMiring;
    }

    @Override
    public double keliling() {
        return alas + tinggi + sisiMiring;
    }

    @Override
    public double luas() {
        return 0.5 * alas * tinggi;
    }

    @Override
    public void setAttribute(double attribute) {
        // Anda bisa menambahkan logika untuk menerima nilai sisi jika perlu
    }
}

