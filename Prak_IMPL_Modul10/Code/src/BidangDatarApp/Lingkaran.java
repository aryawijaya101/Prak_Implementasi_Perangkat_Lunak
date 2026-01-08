package BidangDatarApp;

class Lingkaran extends BidangDatar {
    private double jariJari;

    @Override
    public void setAttribute(double jariJari) {
        this.jariJari = jariJari;
    }

    @Override
    public double luas() {
        return Math.PI * jariJari * jariJari;
    }

    @Override
    public double keliling() {
        return 2 * Math.PI * jariJari;
    }
}
