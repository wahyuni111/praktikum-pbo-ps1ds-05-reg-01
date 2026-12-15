package unguided;

public class Main {
    public static void main(String[] args) {
        ItemTransaksi.catatLogKasir("Membuka transaksi baru untuk Pelanggan #042.");

        ItemTransaksi tiketReguler = new TiketReguler("Interstellar", 40000, 2, 3);
        ItemTransaksi tiketVIP = new TiketVIP("Dune: Part Two", 60000, 2, 25000);
        ItemTransaksi snack = new PaketSnack("Combo Popcorn Caramel + 2 Soda", 1, 55000);

        ItemTransaksi[] daftarTransaksi = {
            tiketReguler,
            tiketVIP,
            snack
        };

        String garis = "+------------------------------------------------------+----------------+";
        System.out.println("=== DAFTAR TRANSAKSI BIOSKOP ===");
        System.out.println(garis);
        System.out.printf("| %-52s | %-14s |%n", "ITEM TRANSAKSI", "TOTAL BAYAR");
        System.out.println(garis);

        double totalTransaksi = 0;
        for (ItemTransaksi item : daftarTransaksi) {
            item.cetakBarisTabel();
            totalTransaksi += item.getNominalBayar();
        }

        System.out.println(garis);
        System.out.printf("| %-52s | Rp%12.1f |%n", "TOTAL TRANSAKSI", totalTransaksi);
        System.out.println(garis);

        ItemTransaksi.catatLogKasir("Transaksi #042 selesai diproses.");
    }
}