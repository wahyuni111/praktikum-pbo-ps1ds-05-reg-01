package caca.guided.guided3.filtering;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class MainFilter {
    public static void main(String[] args) {
        List<Mahasiswa> daftar = new ArrayList<>();
        daftar.add(new Mahasiswa("Ayu", 3.8));
        daftar.add(new Mahasiswa("Bima", 3.2));
        daftar.add(new Mahasiswa("Citra", 3.9));

        System.out.println("Mahasiswa IPK >= 3.5");
        List<Mahasiswa> lulus = daftar.stream()
                .filter(m -> m.getIpk() >= 3.5)
                .collect(Collectors.toList());
        lulus.forEach(System.out::println);

        System.out.println("Cari mahasiswa bernama Citra");
        Mahasiswa hasil = daftar.stream()
                .filter(m -> m.getNama().equals("Citra"))
                .findFirst()
                .orElse(null);
        System.out.println(hasil);
    }
}