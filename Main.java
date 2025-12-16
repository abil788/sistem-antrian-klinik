import java.time.LocalDate;
import java.util.Scanner;

// SISTEM ANTRIAN PASIEN KLINIK

public class Main {
    static final int MAKS = 100;
    static final int LEBAR = 70;

    /* ================== VARIABEL ================== */
    static Scanner in = new Scanner(System.in);
    static Pasien[] data = new Pasien[MAKS];
    static int jumlah = 0;
    static int idOtomatis = 1;
    static long waktu = 0;

    /* ================== PASIEN ================== */
    static class Pasien {
        int id, umur, prioritas;
        String nama, asal, penyakit;
        LocalDate lahir;
        long daftar;
    }

    /* ================== UI ================== */
    static void garis() {
        System.out.println("+" + "-".repeat(LEBAR - 2) + "+");
    }

    static void tengah(String teks) {
        int spasi = (LEBAR - 2 - teks.length()) / 2;
        System.out.println("|" + " ".repeat(spasi) + teks +
                " ".repeat(LEBAR - 2 - teks.length() - spasi) + "|");
    }

    static void header(String judul) {
        garis();
        tengah("SISTEM ANTRIAN PASIEN KLINIK");
        garis();
        tengah(judul.toUpperCase());
        garis();
    }

    /* ================== LOGIKA PENYAKIT ================== */
    static int prioritasPenyakit(String kode) {
        if (kode.equalsIgnoreCase("B")) return 3;
        if (kode.equalsIgnoreCase("S")) return 2;
        return 1;
    }

    static String namaPenyakit(int p) {
        if (p == 3) return "BERAT";
        if (p == 2) return "SEDANG";
        return "RINGAN";
    }

    /* ================== DAFTAR PASIEN ================== */
    static void daftar() {
        header("PENDAFTARAN PASIEN");

        Pasien p = new Pasien();

        p.id = idOtomatis++;

        System.out.print(" Nama            : ");
        p.nama = in.nextLine();

        System.out.print(" Umur            : ");
        p.umur = Integer.parseInt(in.nextLine());

        System.out.print(" Asal            : ");
        p.asal = in.nextLine();

        System.out.print(" Tanggal Lahir   : ");
        p.lahir = LocalDate.parse(in.nextLine());

        System.out.print(" Penyakit [R/S/B]: ");
        p.prioritas = prioritasPenyakit(in.nextLine());
        p.penyakit = namaPenyakit(p.prioritas);

        p.daftar = ++waktu;

        data[jumlah++] = p;

        System.out.println("\n ✅ Pasien berhasil didaftarkan dengan ID: " + p.id);
    }

    /* ================== SORTING ANTRIAN================== */
    static void urutkan() {
        for (int i = 0; i < jumlah - 1; i++) {
            for (int j = 0; j < jumlah - i - 1; j++) {

                boolean tukar = false;

                // Prioritas penyakit (MAX)
                if (data[j].prioritas < data[j + 1].prioritas)
                    tukar = true;

                // Jika prioritas sama → waktu daftar (MIN)
                else if (data[j].prioritas == data[j + 1].prioritas &&
                        data[j].daftar > data[j + 1].daftar)
                    tukar = true;

                if (tukar) {
                    Pasien temp = data[j];
                    data[j] = data[j + 1];
                    data[j + 1] = temp;
                }
            }
        }
    }

    /* ================== TAMPILKAN ANTRIAN ================== */
    static void tampil() {
        header("DAFTAR ANTRIAN");

        if (jumlah == 0) {
            tengah("ANTRIAN KOSONG");
            garis();
            return;
        }

        urutkan();

        System.out.println("| No | Nama            | Umur | Asal       | Penyakit |");
        garis();

        for (int i = 0; i < jumlah; i++) {
            Pasien p = data[i];
            System.out.printf("| %-2d | %-15s | %-4d | %-10s | %-8s |\n",
                    i + 1, p.nama, p.umur, p.asal, p.penyakit);
        }
        garis();
    }

    /* ================== CARI PASIEN ================== */
    static void cari() {
        header("PENCARIAN PASIEN");

        System.out.print(" Masukkan Nama: ");
        String kunci = in.nextLine().toLowerCase();

        boolean ketemu = false;
        garis();

        for (int i = 0; i < jumlah; i++) {
            if (data[i].nama.toLowerCase().contains(kunci)) {
                tengah(data[i].id + " - " + data[i].nama + " (" + data[i].penyakit + ")");
                ketemu = true;
            }
        }

        if (!ketemu) tengah("DATA TIDAK DITEMUKAN");
        garis();
    }

    /* ================== EDIT PASIEN ================== */
    static void edit() {
        header("EDIT DATA PASIEN");

        System.out.print(" ID Pasien : ");
        int id = Integer.parseInt(in.nextLine());

        for (int i = 0; i < jumlah; i++) {
            if (data[i].id == id) {

                System.out.print(" Nama Baru : ");
                String n = in.nextLine();
                if (!n.isEmpty()) data[i].nama = n;

                System.out.print(" Penyakit [R/S/B]: ");
                String p = in.nextLine();
                if (!p.isEmpty()) {
                    data[i].prioritas = prioritasPenyakit(p);
                    data[i].penyakit = namaPenyakit(data[i].prioritas);
                }

                tengah("DATA DIPERBARUI");
                garis();
                return;
            }
        }
    }

    /* ================== HAPUS PASIEN ================== */
    static void hapus() {
        header("HAPUS DATA");

        System.out.print(" ID Pasien : ");
        int id = Integer.parseInt(in.nextLine());

        for (int i = 0; i < jumlah; i++) {
            if (data[i].id == id) {
                for (int j = i; j < jumlah - 1; j++)
                    data[j] = data[j + 1];

                jumlah--;
                tengah("DATA DIHAPUS");
                garis();
                return;
            }
        }
    }

    /* ================== PANGGIL PASIEN ================== */
    static void panggil() {
        header("PEMANGGILAN PASIEN");

        if (jumlah == 0) return;

        urutkan();

        Pasien p = data[0];

        for (int i = 0; i < jumlah - 1; i++)
            data[i] = data[i + 1];

        jumlah--;

        tengah("MEMANGGIL PASIEN");
        tengah(p.nama + " (" + p.penyakit + ")");
        garis();
    }

    /* ================== MENU ================== */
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

    /* ================== MAIN (DO WHILE) ================== */
    public static void main(String[] args) {

        String pilih;
        do {
            menu();
            pilih = in.nextLine();

            switch (pilih) {
                case "1" -> daftar();
                case "2" -> tampil();
                case "3" -> cari();
                case "4" -> edit();
                case "5" -> hapus();
                case "6" -> panggil();
            }

        } while (!pilih.equals("0"));
    }
}
