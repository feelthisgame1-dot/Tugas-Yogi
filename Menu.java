import java.io.*;
import java.util.ArrayList;

// Kelas Menu untuk mengelola daftar item menu
public class Menu {
    private ArrayList<MenuItem> items;

    public Menu() {
        items = new ArrayList<>();
    }

    public void tambahItem(MenuItem item) {
        items.add(item);
    }

    public void tampilMenu() {
        if (items.isEmpty()) {
            System.out.println("Menu kosong.");
        } else {
            for (MenuItem item : items) {
                item.tampilMenu();
            }
        }
    }

    public MenuItem getItemByName(String nama) throws Exception {
        for (MenuItem item : items) {
            if (item.getNama().equalsIgnoreCase(nama)) {
                return item;
            }
        }
        throw new Exception("Item dengan nama '" + nama + "' tidak ditemukan dalam menu.");
    }

    // Simpan menu ke file teks
    public void saveToFile(String filename) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            for (MenuItem item : items) {
                if (item instanceof Makanan) {
                    writer.write("Makanan," + item.getNama() + "," + item.getHarga());
                } else if (item instanceof Minuman) {
                    writer.write("Minuman," + item.getNama() + "," + item.getHarga());
                } else if (item instanceof Diskon) {
                    Diskon d = (Diskon) item;
                    writer.write("Diskon," + d.getNama() + "," + d.getHarga() + "," + d.getDiskon());
                }
                writer.newLine();
            }
            System.out.println("Menu berhasil disimpan ke file: " + filename);
        } catch (IOException e) {
            System.out.println("Error menyimpan menu: " + e.getMessage());
        }
    }

    // Muat menu dari file teks
    public void loadFromFile(String filename) {
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 3) {
                    String type = parts[0];
                    String nama = parts[1];
                    double harga = Double.parseDouble(parts[2]);
                    if (type.equals("Makanan")) {
                        items.add(new Makanan(nama, harga));
                    } else if (type.equals("Minuman")) {
                        items.add(new Minuman(nama, harga));
                    } else if (type.equals("Diskon") && parts.length >= 4) {
                        double diskon = Double.parseDouble(parts[3]);
                        items.add(new Diskon(nama, harga, diskon));
                    }
                }
            }
            System.out.println("Menu berhasil dimuat dari file: " + filename);
        } catch (IOException | NumberFormatException e) {
            System.out.println("Error memuat menu: " + e.getMessage());
        }
    }
}