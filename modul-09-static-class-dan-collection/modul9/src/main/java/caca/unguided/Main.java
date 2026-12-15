package caca.unguided;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class Main {
    private static void cetakTabel(String judul, List<EksperimenModel> data) {
        String garis = "+-----------------------+----------+---------------+";
        System.out.println("\n" + judul);
        System.out.println(garis);
        System.out.printf("| %-21s | %-8s | %-13s |%n", "Nama Model", "Akurasi", "Waktu (detik)");
        System.out.println(garis);
        for (EksperimenModel m : data) {
            System.out.printf("| %-21s | %8.2f | %13d |%n",
                    m.getNamaModel(), m.getAkurasi(), m.getWaktuTraining());
        }
        System.out.println(garis);
    }

    public static void main(String[] args) {
        List<EksperimenModel> daftarEksperimen = new ArrayList<>();
        daftarEksperimen.add(new EksperimenModel("Logistic Regression", 0.82, 12));
        daftarEksperimen.add(new EksperimenModel("Random Forest", 0.91, 45));
        daftarEksperimen.add(new EksperimenModel("SVM", 0.87, 60));
        daftarEksperimen.add(new EksperimenModel("KNN", 0.79, 5));
        daftarEksperimen.add(new EksperimenModel("Decision Tree", 0.84, 8));

        System.out.println("====================================================");
        System.out.println("Jumlah eksperimen: " + EksperimenModel.getJumlahEksperimen());
        System.out.println("====================================================");

        List<EksperimenModel> urutAkurasi = new ArrayList<>(daftarEksperimen);
        Collections.sort(urutAkurasi);
        cetakTabel("Sorted by akurasi", urutAkurasi);

        List<EksperimenModel> urutWaktu = new ArrayList<>(daftarEksperimen);
        Collections.sort(urutWaktu, new ComparatorWaktuTraining());
        cetakTabel("Sorted by waktu training", urutWaktu);

        List<EksperimenModel> akurasiTinggi = daftarEksperimen.stream()
                .filter(m -> m.getAkurasi() >= 0.85)
                .collect(Collectors.toList());
        cetakTabel("Model dengan akurasi minimal 0.85", akurasiTinggi);

        System.out.println("\nPencarian model KNN");
        EksperimenModel hasilKnn = daftarEksperimen.stream()
                .filter(m -> m.getNamaModel().equals("KNN"))
                .findFirst()
                .orElse(null);
        System.out.println("Hasil: " + hasilKnn);
    }
}