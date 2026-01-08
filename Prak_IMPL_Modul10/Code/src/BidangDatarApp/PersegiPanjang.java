package BidangDatarApp;

class PersegiPanjang extends BidangDatar {
    private double panjang;
    private double lebar;

    @Override
    public void setAttribute(double panjang) {
        this.panjang = panjang;
    }

    public void setLebar(double lebar) {
        this.lebar = lebar;
    }

    @Override
    public double luas() {
        return panjang * lebar;
    }

    @Override
    public double keliling() {
        return 2 * panjang + 2 * lebar;
    }
}
