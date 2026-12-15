package unguided;

public interface ItemTransaksi {
    double getNominalBayar();
    String getNamaTransaksi();

    default void cetakRincianItem() {
        System.out.println(getNamaTransaksi() + " | Total: Rp" + getNominalBayar());
    }

    default void cetakBarisTabel() {
        System.out.printf("| %-52s | Rp%12.1f |%n", getNamaTransaksi(), getNominalBayar());
    }

    static void catatLogKasir(String pesan) {
        System.out.println("[LOG SISTEM KASIR] " + pesan);
    }
}