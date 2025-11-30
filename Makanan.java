// kelas turunan Makanan dari MenuItem
public class Makanan extends MenuItem {
    public Makanan(String nama, double harga) {
        super(nama, harga);
    }

    @Override
    public void tampilMenu() {
        System.out.println("Makanan : " + getNama() + "- Harga: " + getHarga());
    }
}
