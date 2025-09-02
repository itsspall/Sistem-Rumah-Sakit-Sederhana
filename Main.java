import java.util.ArrayList;
import java.util.Scanner;

class Pasien {
    private String idPasien;
    private String nama;
    private int umur;
    private String penyakit;

    public Pasien(String idPasien, String nama, int umur, String penyakit) {
        this.idPasien = idPasien;
        this.nama = nama;
        this.umur = umur;
        this.penyakit = penyakit;
    }

    public String getInfo() {
        return nama + " (ID: " + idPasien + ", Usia: " + umur + " tahun, Penyakit: " + penyakit + ")";
    }
}

class Dokter {
    private String idDokter;
    private String nama;
    private String spesialis;

    public Dokter(String idDokter, String nama, String spesialis) {
        this.idDokter = idDokter;
        this.nama = nama;
        this.spesialis = spesialis;
    }

    public void     (Pasien p) {
        System.out.println("Dokter " + nama + 
                           " (ID: " + idDokter + ", Spesialis: " + spesialis + 
                           ") sedang melayani pasien " + p.getInfo());
    }

    @Override
    public String toString() {
        return nama + " (ID: " + idDokter + ", Spesialis: " + spesialis + ")";
    }
}

class Obat {
    private String idObat;
    private String namaObat;
    private String dosis;

    public Obat(String idObat, String namaObat, String dosis) {
        this.idObat = idObat;
        this.namaObat = namaObat;
        this.dosis = dosis;
    }

    public String getInfoObat() {
        return namaObat + " (ID: " + idObat + ", Dosis: " + dosis + ")";
    }
}

class RumahSakit {
    private String namaRS;
    private String alamat;
    private ArrayList<Pasien> daftarPasien = new ArrayList<>();
    private ArrayList<Dokter> daftarDokter = new ArrayList<>();
    private ArrayList<Obat> daftarObat = new ArrayList<>();

    public RumahSakit(String namaRS, String alamat) {
        this.namaRS = namaRS;
        this.alamat = alamat;
    }

    public void tambahPasien(Pasien p) {
        daftarPasien.add(p);
    }

    public void tambahDokter(Dokter d) {
        daftarDokter.add(d);
    }

    public void tambahObat(Obat o) {
        daftarObat.add(o);
    }

    public void tampilkanData() {
        System.out.println("=== Data Rumah Sakit " + namaRS + " ===");
        System.out.println("Alamat: " + alamat);

        System.out.println("\nDaftar Pasien:");
        for (Pasien p : daftarPasien) {
            System.out.println("- " + p.getInfo());
        }

        System.out.println("\nDaftar Dokter:");
        for (Dokter d : daftarDokter) {
            System.out.println("- " + d);
        }

        System.out.println("\nDaftar Obat:");
        for (Obat o : daftarObat) {
            System.out.println("- " + o.getInfoObat());
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Buat Rumah Sakit
        System.out.print("Masukkan nama Rumah Sakit: ");
        String namaRS = input.nextLine();
        System.out.print("Masukkan alamat Rumah Sakit: ");
        String alamatRS = input.nextLine();
        RumahSakit rs = new RumahSakit(namaRS, alamatRS);

        // Input jumlah pasien
        System.out.print("\nBerapa jumlah pasien yang ingin ditambahkan? ");
        int jumlahPasien = input.nextInt();
        input.nextLine();

        for (int i = 0; i < jumlahPasien; i++) {
            System.out.println("\nInput data pasien ke-" + (i+1));
            System.out.print("ID Pasien: ");
            String idPasien = input.nextLine();
            System.out.print("Nama Pasien: ");
            String nama = input.nextLine();
            System.out.print("Usia: ");
            int usia = input.nextInt();
            input.nextLine();
            System.out.print("Penyakit: ");
            String penyakit = input.nextLine();

            Pasien p = new Pasien(idPasien, nama, usia, penyakit);
            rs.tambahPasien(p);
        }

        // Input jumlah dokter
        System.out.print("\nBerapa jumlah dokter yang ingin ditambahkan? ");
        int jumlahDokter = input.nextInt();
        input.nextLine();

        for (int i = 0; i < jumlahDokter; i++) {
            System.out.println("\nInput data dokter ke-" + (i+1));
            System.out.print("ID Dokter: ");
            String idDokter = input.nextLine();
            System.out.print("Nama Dokter: ");
            String nama = input.nextLine();
            System.out.print("Spesialis: ");
            String spesialis = input.nextLine();

            Dokter d = new Dokter(idDokter, nama, spesialis);
            rs.tambahDokter(d);
        }

        // Input jumlah obat
        System.out.print("\nBerapa jumlah obat yang ingin ditambahkan? ");
        int jumlahObat = input.nextInt();
        input.nextLine();

        for (int i = 0; i < jumlahObat; i++) {
            System.out.println("\nInput data obat ke-" + (i+1));
            System.out.print("ID Obat: ");
            String idObat = input.nextLine();
            System.out.print("Nama Obat: ");
            String namaObat = input.nextLine();
            System.out.print("Dosis: ");
            String dosis = input.nextLine();

            Obat o = new Obat(idObat, namaObat, dosis);
            rs.tambahObat(o);
        }

        // Tampilkan semua data
        System.out.println("\n=============================");
        rs.tampilkanData();
    }
}
