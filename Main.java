import java.time.LocalDate;
import java.util.*;

public class Main {

    enum Penyakit {
        RINGAN(1), SEDANG(2), BERAT(3);
        int prioritas;
        Penyakit(int p) { prioritas = p; }
    }

    static class Pasien {
        int id, umur;
        String nama, asal;
        LocalDate lahir;
        Penyakit penyakit;
        long daftar;

        Pasien(int id, String nama, int umur, String asal, LocalDate lahir, Penyakit p, long d) {
            this.id = id; this.nama = nama; this.umur = umur;
            this.asal = asal; this.lahir = lahir;
            this.penyakit = p; this.daftar = d;
        }
    }

    static class Urut implements Comparator<Pasien> {
        public int compare(Pasien a, Pasien b) {
            if (b.penyakit.prioritas != a.penyakit.prioritas)
                return b.penyakit.prioritas - a.penyakit.prioritas;
            return Long.compare(a.daftar, b.daftar);
        }
    }

    static Scanner in = new Scanner(System.in);
    static Map<Integer, Pasien> data = new HashMap<>();
    static int id = 1;
    static long waktu = 0;
    static final int LEBAR = 70;

    static void garis() {
        System.out.println("+" + "-".repeat(LEBAR - 2) + "+");
    }

    static void tengah(String teks) {
        int spasi = (LEBAR - 2 - teks.length()) / 2;
        System.out.println("|" + " ".repeat(spasi) + teks + " ".repeat(LEBAR - 2 - teks.length() - spasi) + "|");
    }

    static void header(String judul) {
        garis();
        tengah("SISTEM ANTRIAN PASIEN KLINIK");
        garis();
        tengah(judul.toUpperCase());
        garis();
    }

    static Penyakit baca(String s) {
        s = s.toUpperCase();
        if (s.equals("B")) return Penyakit.BERAT;
        if (s.equals("S")) return Penyakit.SEDANG;
        return Penyakit.RINGAN;
    }

    static PriorityQueue<Pasien> antrian() {
        PriorityQueue<Pasien> q = new PriorityQueue<>(new Urut());
        q.addAll(data.values());
        return q;
    }

    static void daftar() {
        header("PENDAFTARAN PASIEN");

        System.out.print(" Nama            : ");
        String nama = in.nextLine();

        System.out.print(" Umur            : ");
        int umur = Integer.parseInt(in.nextLine());

        System.out.print(" Asal            : ");
        String asal = in.nextLine();

        System.out.print(" Tanggal Lahir   : ");
        LocalDate lahir = LocalDate.parse(in.nextLine());

        System.out.print(" Penyakit [R/S/B]: ");
        Penyakit p = baca(in.nextLine());

        data.put(id, new Pasien(id, nama, umur, asal, lahir, p, ++waktu));
        System.out.println("\n ✅ Pasien berhasil didaftarkan dengan ID: " + id++);
    }

    static void tampil() {
        header("DAFTAR ANTRIAN");

        PriorityQueue<Pasien> q = antrian();
        if (q.isEmpty()) {
            tengah("ANTRIAN KOSONG");
            garis();
            return;
        }

        System.out.println("| No | Nama            | Umur | Asal       | Penyakit |");
        garis();

        int no = 1;
        while (!q.isEmpty()) {
            Pasien p = q.poll();
            System.out.printf("| %-2d | %-15s | %-4d | %-10s | %-8s |\n",
                    no++, p.nama, p.umur, p.asal, p.penyakit);
        }
        garis();
    }

    static void cari() {
        header("PENCARIAN PASIEN");
        System.out.print(" Masukkan Nama: ");
        String k = in.nextLine().toLowerCase();

        garis();
        for (Pasien p : data.values())
            if (p.nama.toLowerCase().contains(k))
                tengah(p.id + " - " + p.nama + " (" + p.penyakit + ")");
        garis();
    }

    static void edit() {
        header("EDIT DATA PASIEN");
        System.out.print(" ID Pasien : ");
        int i = Integer.parseInt(in.nextLine());

        Pasien p = data.get(i);
        if (p == null) return;

        System.out.print(" Nama Baru : ");
        String n = in.nextLine();
        if (!n.isEmpty()) p.nama = n;

        System.out.print(" Penyakit [R/S/B]: ");
        String t = in.nextLine();
        if (!t.isEmpty()) p.penyakit = baca(t);

        tengah("DATA DIPERBARUI");
        garis();
    }

    static void hapus() {
        header("HAPUS DATA");
        System.out.print(" ID Pasien : ");
        int i = Integer.parseInt(in.nextLine());
        data.remove(i);
        tengah("DATA DIHAPUS");
        garis();
    }

    static void panggil() {
        header("PEMANGGILAN PASIEN");
        PriorityQueue<Pasien> q = antrian();
        if (q.isEmpty()) return;

        Pasien p = q.poll();
        data.remove(p.id);
        tengah("MEMANGGIL PASIEN");
        tengah(p.nama + " (" + p.penyakit + ")");
        garis();
    }

    static void menu() {
        garis();
        tengah("MENU UTAMA");
        garis();
        System.out.println("""
        | 1 | Daftar Pasien                                                  |
        | 2 | Tampilkan Antrian                                              |
        | 3 | Cari Pasien                                                    |
        | 4 | Edit Data Pasien                                               |
        | 5 | Hapus Data Pasien                                              |
        | 6 | Panggil Pasien                                                 |
        | 0 | Keluar                                                         |
        """);
        garis();
        System.out.print(" Pilih Menu : ");
    }

    public static void main(String[] args) {
        while (true) {
            menu();
            String p = in.nextLine();
            if (p.equals("0")) break;
            if (p.equals("1")) daftar();
            if (p.equals("2")) tampil();
            if (p.equals("3")) cari();
            if (p.equals("4")) edit();
            if (p.equals("5")) hapus();
            if (p.equals("6")) panggil();
        }
    }
}
