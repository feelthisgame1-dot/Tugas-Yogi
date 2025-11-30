import java.io.*;
import java.util.ArrayList;

// Kelas pesanan untuk mengelola pesanan pelanggan
public class Pesanan {
    private ArrayList<MenuItem> itemsPesanan;

    public Pesanan() {
        itemsPesanan = new ArrayList<>();
    }

    public void tambahItem(MenuItem item) {
        itemsPesanan.add(item);
    }

    public double hitungTotal() {
        double total = 0;
        double diskonTotal = 0;
        for (MenuItem item: itemsPesanan) {
            if ( item instanceof Diskon ) {
                diskonTotal += ((Diskon) item). getDiskon();
            } else {
                total += item.getHarga();
            }
        }
        return Math.max(0, total-diskonTotal); // Pastikan tidak negatif
    }

    public void tampilStruk() {
        if (itemsPesanan.isEmpty()) {
            System.out.println("Pesanan Kosong");
        } else {
            System.out.println("=== STRUK PESANAN ===");
            for (MenuItem item : itemsPesanan) {
                item.tampilMenu();
            }
            System.out.println("Total Biaya: " + hitungTotal());
        }
    }

    //Simpan struk ke file teks
    public void saveStrukToFile(String filename ) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))){
            writer.write("=== STRUK PESANAN \n");
            for (MenuItem item : itemsPesanan) {
                if(item instanceof Makanan) {
                    writer.write("Makanan: " + item. getNama() +","+ item.getHarga() + "\n" );
                } else if (item instanceof Minuman) {
                    writer.write("Minuman: " + item.getNama() + "," + item.getHarga() +"\n" );
                } else if (item instanceof Diskon) {
                    Diskon d = (Diskon) item;
                    writer.write("Diskon :" + item.getNama() + " - Potongan : " + d.getDiskon() + "\n");   
                }
             }
             writer.write("Total Biaya : " + hitungTotal() + "\n");
             System.out.println("Struk berhasil disimpan ke file" + filename);
        } catch (IOException e) {
            System.out.println("Error Menyimpan struk : " + e.getMessage());
        }
    }
}
