import java.io.*;

class FileManager {

    public static void simpanMenu(Menu menu) {

        try (PrintWriter pw = new PrintWriter("menu.txt")) {

            for (MenuItem item : menu.getDaftarMenu()) {

                pw.println(item.getNama() + "," +
                        item.getHarga() + "," +
                        item.getKategori());
            }

            System.out.println("Menu berhasil disimpan.");

        } catch (IOException e) {
            System.out.println("Gagal menyimpan menu.");
        }
    }

    public static void simpanStruk(Pesanan pesanan) {

        try (PrintWriter pw = new PrintWriter("struk.txt")) {

            for (MenuItem item : pesanan.getDaftarPesanan()) {

                pw.println(item.getNama() +
                        " - Rp" +
                        item.getHarga());
            }

            pw.println("------------------");
            pw.println("TOTAL = Rp" + pesanan.hitungTotal());

            System.out.println("Struk berhasil disimpan.");

        } catch (IOException e) {
            System.out.println("Gagal menyimpan struk.");
        }
    }
}