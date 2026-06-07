import java.util.ArrayList;

class Pesanan {
    private ArrayList<MenuItem> daftarPesanan;

    public Pesanan() {
        daftarPesanan = new ArrayList<>();
    }

    public void tambahPesanan(MenuItem item) {
        daftarPesanan.add(item);
    }

    public double hitungTotal() {

        double total = 0;
        double diskonPersen = 0;

        for (MenuItem item : daftarPesanan) {

            if (item instanceof Diskon) {
                Diskon d = (Diskon) item;
                diskonPersen = d.getDiskon();
            } else {
                total += item.getHarga();
            }
        }

        total = total - (total * diskonPersen / 100);

        return total;
    }

    public void tampilStruk() {

        System.out.println("\n===== STRUK =====");

        for (MenuItem item : daftarPesanan) {
            item.tampilMenu();
        }

        System.out.println("------------------");
        System.out.println("Total : Rp" + hitungTotal());
    }

    public ArrayList<MenuItem> getDaftarPesanan() {
        return daftarPesanan;
    }
}