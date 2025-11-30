import java.util.Scanner;

// Kelas utama dengan menu utama
public class ManajemenRestoran {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Menu menu = new Menu();
        Pesanan pesanan = new Pesanan();

        // Muat menu dari file jika ada
        menu.loadFromFile("menu.txt");

        boolean running = true;
        while (running) {
            System.out.println("\n=== Menu Utama Manajemen Restoran ===");
            System.out.println("1. Tambah Item ke Menu");
            System.out.println("2. Tampilkan Menu Restoran");
            System.out.println("3. Terima Pesanan");
            System.out.println("4. Hitung dan Tampilkan Struk Pesanan");
            System.out.println("5. Simpan Menu ke File");
            System.out.println("6. Simpan Struk ke File");
            System.out.println("7. Keluar");
            System.out.print("Pilih opsi: ");
            
            // Gunakan nextLine() dan parse ke int untuk menghindari InputMismatchException
            String input = scanner.nextLine();
            int pilihan;
            try {
                pilihan = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Input tidak valid. Harap masukkan angka 1-7.");
                continue; // Kembali ke awal loop
            }

            switch (pilihan) {
                case 1:
                    System.out.print("Jenis item (Makanan/Minuman/Diskon): ");
                    String jenis = scanner.nextLine();
                    System.out.print("Nama: ");
                    String nama = scanner.nextLine();
                    System.out.print("Harga: ");
                    double harga = scanner.nextDouble();
                    scanner.nextLine(); // Consume newline
                    if (jenis.equalsIgnoreCase("Makanan")) {
                        menu.tambahItem(new Makanan(nama, harga));
                    } else if (jenis.equalsIgnoreCase("Minuman")) {
                        menu.tambahItem(new Minuman(nama, harga));
                    } else if (jenis.equalsIgnoreCase("Diskon")) {
                        System.out.print("Jumlah Diskon: ");
                        double diskon = scanner.nextDouble();
                        scanner.nextLine(); // Consume newline
                        menu.tambahItem(new Diskon(nama, harga, diskon));
                    } else {
                        System.out.println("Jenis tidak valid.");
                    }
                    break;
                case 2:
                    menu.tampilMenu();
                    break;
                case 3:
                    System.out.print("Masukkan nama item yang dipesan: ");
                    String namaPesanan = scanner.nextLine();
                    try {
                        MenuItem item = menu.getItemByName(namaPesanan);
                        pesanan.tambahItem(item);
                        System.out.println("Item berhasil ditambahkan ke pesanan.");
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                case 4:
                    pesanan.tampilStruk();
                    break;
                case 5:
                    menu.saveToFile("menu.txt");
                    break;
                case 6:
                    pesanan.saveStrukToFile("struk.txt");
                    break;
                case 7:
                    running = false;
                    System.out.println("Keluar dari program.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid. Harap pilih 1-7.");
            }
        }
        scanner.close();
    }
}
