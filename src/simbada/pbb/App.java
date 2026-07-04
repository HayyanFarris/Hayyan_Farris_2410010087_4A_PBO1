package simbada.pbb;

import java.io.*;
import java.util.InputMismatchException;
import java.util.Scanner;

public class App {

    private static DataPenduduk dataPenduduk = new DataPenduduk();
    private static final String FILE_INPUT = "penduduk.txt";
    private static final String FILE_OUTPUT = "laporan_pbb.txt";

    public static void main(String[] args) {
        // Auto-create file penduduk.txt jika belum ada
        try {
            File fileInput = new File(FILE_INPUT);
            if (!fileInput.exists()) {
                fileInput.createNewFile();
                System.out.println("File " + FILE_INPUT + " belum tersedia. Dibuat otomatis (kosong).");
            }
        } catch (IOException e) {
            System.err.println("Gagal membuat file " + FILE_INPUT + ": " + e.getMessage());
        }

        Scanner scanner = new Scanner(System.in);
        int pilihan = -1;

        do {
            System.out.println("\n===== MENU SISTEM ADMINISTRASI KEPENDUDUKAN & PBB =====");
            System.out.println("1. Tambah Penduduk");
            System.out.println("2. Tambah Wajib Pajak + Data PBB");
            System.out.println("3. Tampilkan Semua Data");
            System.out.println("4. Hitung Pajak Penghasilan");
            System.out.println("5. Simpan Data Penduduk");
            System.out.println("6. Simpan Laporan PBB");
            System.out.println("7. Baca File");
            System.out.println("0. Keluar");
            System.out.print("Pilih: ");

            try {
                pilihan = scanner.nextInt();
                scanner.nextLine();
            } catch (InputMismatchException e) {
                System.err.println("Harap masukkan angka!");
                scanner.nextLine();
                pilihan = -1;
                continue;
            }

            switch (pilihan) {
                case 1: tambahPenduduk(scanner); break;
                case 2: tambahWajibPajak(scanner); break;
                case 3: dataPenduduk.tampilSemuaData(); break;
                case 4: hitungPajakPenghasilan(scanner); break;
                case 5: simpanDataPenduduk(); break;
                case 6: simpanLaporanPBB(); break;
                case 7: bacaFileData(); break;
                case 0: System.out.println("Terima kasih. Program selesai."); break;
                default: System.out.println("Pilihan tidak valid.");
            }
        } while (pilihan != 0);

        scanner.close();
    }

    private static void tambahPenduduk(Scanner sc) {
        System.out.print("NIK: "); String nik = sc.nextLine();
        System.out.print("Nama: "); String nama = sc.nextLine();
        System.out.print("Alamat: "); String alamat = sc.nextLine();
        dataPenduduk.tambahPenduduk(new Penduduk(nik, nama, alamat));
        System.out.println("Penduduk berhasil ditambahkan.");
    }

    private static void tambahWajibPajak(Scanner sc) {
        System.out.print("NIK: "); String nik = sc.nextLine();
        System.out.print("Nama: "); String nama = sc.nextLine();
        System.out.print("Alamat: "); String alamat = sc.nextLine();
        System.out.print("NPWP: "); String npwp = sc.nextLine();
        WajibPajak wp = new WajibPajak(nik, nama, alamat, npwp);

        System.out.println("--- Data Tanah dan Bangunan ---");
        System.out.print("NOP: "); String nop = sc.nextLine();
        double lt=0, lb=0, njopT=0, njopB=0;
        try {
            System.out.print("Luas Tanah (m2): "); lt = Double.parseDouble(sc.nextLine());
            System.out.print("Luas Bangunan (m2): "); lb = Double.parseDouble(sc.nextLine());
            System.out.print("NJOP Tanah per m2: "); njopT = Double.parseDouble(sc.nextLine());
            System.out.print("NJOP Bangunan per m2: "); njopB = Double.parseDouble(sc.nextLine());
        } catch (NumberFormatException e) {
            System.err.println("Input angka tidak valid. Data PBB diset 0.");
        }
        wp.setDataPBB(new PBB_TanahBangunan(nop, lt, lb, njopT, njopB));
        dataPenduduk.tambahWajibPajak(wp);
        System.out.println("Wajib Pajak beserta data PBB berhasil ditambahkan.");
    }

    private static void hitungPajakPenghasilan(Scanner sc) {
        System.out.print("Masukkan NIK wajib pajak: ");
        String nik = sc.nextLine();
        WajibPajak found = null;
        for (WajibPajak wp : dataPenduduk.getDaftarWP()) {
            if (wp.getNik().equals(nik)) { found = wp; break; }
        }
        if (found == null) {
            System.out.println("Wajib pajak dengan NIK tersebut tidak ditemukan.");
            return;
        }
        System.out.println("\n--- Data Wajib Pajak ---");
        System.out.printf("NIK   : %s%n", found.getNik());
        System.out.printf("Nama  : %s%n", found.getNama());
        System.out.printf("Alamat: %s%n", found.getAlamat());
        System.out.printf("NPWP  : %s%n", found.getNpwp());
        if (found.getDataPBB() != null) {
            System.out.printf("PBB terutang: Rp %,.0f%n", found.getDataPBB().hitungPajak());
        } else {
            System.out.println("(Belum memiliki data PBB)");
        }
        System.out.print("\nMasukkan penghasilan tahunan wajib pajak: ");
        try {
            double penghasilan = Double.parseDouble(sc.nextLine());
            double pajak = found.hitungPajak(penghasilan);
            System.out.println("\n--- Hasil Perhitungan Pajak Penghasilan ---");
            System.out.printf("Penghasilan setahun : Rp %,.0f%n", penghasilan);
            System.out.printf("Pajak terutang       : Rp %,.0f%n", pajak);
        } catch (NumberFormatException e) {
            System.err.println("Input penghasilan tidak valid.");
        }
    }

    // Menu 5: simpan semua data ke penduduk.txt
    private static void simpanDataPenduduk() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_INPUT))) {
            bw.write(dataPenduduk.toFileStringSemua());
            System.out.println("Data penduduk & wajib pajak berhasil disimpan ke " + FILE_INPUT);
        } catch (IOException e) {
            System.err.println("Gagal menyimpan data: " + e.getMessage());
        }
    }

    // Menu 6: load data dari penduduk.txt
    private static void bacaFileData() {
        dataPenduduk.clearAll();
        try {
            bacaFilePenduduk(FILE_INPUT);
            System.out.println("Data dari file berhasil dimuat.");
        } catch (IOException e) {
            System.err.println("Gagal membaca file: " + e.getMessage());
        }
    }

    // Menu 7: simpan laporan PBB
    private static void simpanLaporanPBB() {
        File file = new File(FILE_OUTPUT);
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {
            bw.write("=== LAPORAN DATA WAJIB PAJAK DAN PBB ===\n");
            for (WajibPajak wp : dataPenduduk.getDaftarWP()) {
                bw.write("NIK: " + wp.getNik() + ", Nama: " + wp.getNama() +
                        ", NPWP: " + wp.getNpwp() + "\n");
                if (wp.getDataPBB() != null) {
                    bw.write("   PBB Terutang: Rp " +
                            String.format("%,.0f", wp.getDataPBB().hitungPajak()) + "\n");
                }
                bw.write("---\n");
            }
            System.out.println("Laporan berhasil disimpan ke " + FILE_OUTPUT);
        } catch (IOException e) {
            System.err.println("Gagal menyimpan laporan: " + e.getMessage());
        }
    }

    // Helper baca file
    private static void bacaFilePenduduk(String filePath) throws IOException {
        File file = new File(filePath);
        if (!file.exists()) {
            System.out.println("File " + filePath + " tidak ditemukan. Data tetap kosong.");
            return;
        }
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            int baris = 0;
            while ((line = br.readLine()) != null) {
                baris++;
                line = line.trim();
                if (line.isEmpty()) continue;
                String[] parts = line.split(",");
                if (parts[0].equalsIgnoreCase("P")) {
                    if (parts.length < 4) throw new IOException("Baris " + baris + ": Data penduduk tidak lengkap.");
                    dataPenduduk.tambahPenduduk(new Penduduk(parts[1], parts[2], parts[3]));
                } else if (parts[0].equalsIgnoreCase("W")) {
                    if (parts.length < 10) throw new IOException("Baris " + baris + ": Data wajib pajak tidak lengkap.");
                    WajibPajak wp = new WajibPajak(parts[1], parts[2], parts[3], parts[4]);
                    try {
                        double lt = Double.parseDouble(parts[6]);
                        double lb = Double.parseDouble(parts[7]);
                        double njopT = Double.parseDouble(parts[8]);
                        double njopB = Double.parseDouble(parts[9]);
                        wp.setDataPBB(new PBB_TanahBangunan(parts[5], lt, lb, njopT, njopB));
                    } catch (NumberFormatException e) {
                        throw new IOException("Baris " + baris + ": Format angka salah pada data PBB.");
                    }
                    dataPenduduk.tambahWajibPajak(wp);
                } else {
                    throw new IOException("Baris " + baris + ": Prefix tidak dikenal (harus P atau W).");
                }
            }
            System.out.println("Total penduduk: " + dataPenduduk.getDaftarPenduduk().size() +
                    ", wajib pajak: " + dataPenduduk.getDaftarWP().size() + " berhasil dibaca.");
        }
    }
}