// Kelas turunan Minuman dari MenuItem
public class Minuman extends MenuItem{
    public Minuman(String nama, double harga) {
        super(nama, harga);
    }

    @Override
    public void tampilMenu() {
        System.out.println("Minuman: " + getNama() + "- Harga: " + getHarga()); 
    }  
}
