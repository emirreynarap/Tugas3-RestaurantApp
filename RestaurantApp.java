import java.util.Scanner;

public class RestaurantApp {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Menu menu = new Menu();
        Pesanan pesanan = new Pesanan();

        int pilihan;

        do {

            System.out.println("\n===== RESTORAN =====");
            System.out.println("1. Tambah Menu");
            System.out.println("2. Tampilkan Menu");
            System.out.println("3. Pesan Menu");
            System.out.println("4. Hitung Total");
            System.out.println("5. Cetak Struk");
            System.out.println("6. Simpan Menu");
            System.out.println("7. Simpan Struk");
            System.out.println("0. Keluar");

            System.out.print("Pilihan : ");
            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {

                case 1:

                    System.out.println("1. Makanan");
                    System.out.println("2. Minuman");
                    System.out.println("3. Diskon");

                    int jenis = input.nextInt();
                    input.nextLine();

                    System.out.print("Nama : ");
                    String nama = input.nextLine();

                    System.out.print("Harga : ");
                    double harga = input.nextDouble();
                    input.nextLine();

                    if (jenis == 1) {

                        System.out.print("Jenis makanan : ");
                        String jm = input.nextLine();

                        menu.tambahMenu(
                                new Makanan(nama, harga,
                                        "Makanan", jm));

                    } else if (jenis == 2) {

                        System.out.print("Jenis minuman : ");
                        String jn = input.nextLine();

                        menu.tambahMenu(
                                new Minuman(nama, harga,
                                        "Minuman", jn));

                    } else if (jenis == 3) {

                        System.out.print("Diskon (%) : ");
                        double d = input.nextDouble();

                        menu.tambahMenu(
                                new Diskon(nama, harga,
                                        "Diskon", d));
                    }

                    break;

                case 2:

                    menu.tampilkanMenu();
                    break;

                case 3:

                    try {

                        menu.tampilkanMenu();

                        System.out.print(
                                "Pilih nomor menu : ");

                        int nomor = input.nextInt();

                        MenuItem item = menu.getItem(nomor - 1);

                        pesanan.tambahPesanan(item);

                        System.out.println(
                                "Pesanan berhasil ditambahkan.");

                    } catch (Exception e) {

                        System.out.println(
                                e.getMessage());
                    }

                    break;

                case 4:

                    System.out.println(
                            "Total Bayar : Rp" +
                                    pesanan.hitungTotal());

                    break;

                case 5:

                    pesanan.tampilStruk();
                    break;

                case 6:

                    FileManager.simpanMenu(menu);
                    break;

                case 7:

                    try {
                        FileManager.simpanStruk(pesanan);
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 0:

                    System.out.println(
                            "Terima kasih.");
                    break;

                default:

                    System.out.println(
                            "Pilihan tidak tersedia.");
            }

        } while (pilihan != 0);

        input.close();
    }
}