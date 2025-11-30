// Kelas Turunan Diskon dari MenuItem
public class Diskon extends MenuItem {
    private double diskon; // Diskon sebagai jumlah potongan harga

    public Diskon(String nama, double harga, double diskon) {
        super(nama, harga);
        this.diskon = diskon;
    }

    public double getDiskon() {
        return diskon;
    }

    public void setDiskon(double diskon) {
        this.diskon = diskon;
    }

    @Override
    public void tampilMenu() {
        System.out.println("Diskon : " + getHarga() + " - Potongan: " + diskon);
    }
}
