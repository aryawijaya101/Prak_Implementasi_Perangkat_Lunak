package BidangDatarApp;

class Persegi extends BidangDatar {
    private double sisi;

    @Override
    public void setAttribute(double sisi) {
        this.sisi = sisi;
    }

    @Override
    public double luas() {
        return sisi * sisi;
    }

    @Override
    public double keliling() {
        return 4 * sisi;
    }
}
