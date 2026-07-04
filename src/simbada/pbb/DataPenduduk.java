package simbada.pbb;

import java.util.ArrayList;

public class DataPenduduk {

    private ArrayList<Penduduk> daftarPenduduk;
    private ArrayList<WajibPajak> daftarWP;

    public DataPenduduk() {
        daftarPenduduk = new ArrayList<>();
        daftarWP = new ArrayList<>();
    }

    public void tambahPenduduk(Penduduk p) {
        daftarPenduduk.add(p);
    }

    public void tambahWajibPajak(WajibPajak wp) {
        daftarWP.add(wp);
    }

    public ArrayList<Penduduk> getDaftarPenduduk() {
        return daftarPenduduk;
    }

    public ArrayList<WajibPajak> getDaftarWP() {
        return daftarWP;
    }

    public void clearAll() {
        daftarPenduduk.clear();
        daftarWP.clear();
    }

    public void tampilSemuaData() {
        if (daftarPenduduk.isEmpty()) {
            System.out.println("\n=== DATA PENDUDUK === (belum ada data)");
        } else {
            System.out.println("\n=== DATA PENDUDUK ===");
            System.out.printf("%-16s %-20s %-25s%n", "NIK", "Nama", "Alamat");
            System.out.println("-".repeat(65));
            for (Penduduk p : daftarPenduduk) {
                System.out.printf("%-16s %-20s %-25s%n",
                        p.getNik(), p.getNama(), p.getAlamat());
            }
            System.out.println("Total penduduk: " + daftarPenduduk.size());
        }

        if (daftarWP.isEmpty()) {
            System.out.println("\n=== DATA WAJIB PAJAK === (belum ada data)");
        } else {
            System.out.println("\n=== DATA WAJIB PAJAK ===");
            System.out.printf("%-16s %-20s %-25s %-18s %-15s%n",
                    "NIK", "Nama", "Alamat", "NPWP", "PBB Terutang");
            System.out.println("-".repeat(100));
            for (WajibPajak wp : daftarWP) {
                String pbbStr = "-";
                if (wp.getDataPBB() != null) {
                    pbbStr = "Rp " + String.format("%,.0f", wp.getDataPBB().hitungPajak());
                }
                System.out.printf("%-16s %-20s %-25s %-18s %-15s%n",
                        wp.getNik(), wp.getNama(), wp.getAlamat(),
                        wp.getNpwp(), pbbStr);
            }
            System.out.println("Total wajib pajak: " + daftarWP.size());
        }
    }

    // Menghasilkan string untuk menyimpan SEMUA data ke file penduduk.txt
    public String toFileStringSemua() {
        StringBuilder sb = new StringBuilder();
        // Tulis data Penduduk
        for (Penduduk p : daftarPenduduk) {
            sb.append("P,").append(p.getNik()).append(",")
                    .append(p.getNama()).append(",").append(p.getAlamat()).append("\n");
        }
        // Tulis data WajibPajak
        for (WajibPajak wp : daftarWP) {
            sb.append("W,").append(wp.getNik()).append(",")
                    .append(wp.getNama()).append(",").append(wp.getAlamat()).append(",")
                    .append(wp.getNpwp()).append(",");
            if (wp.getDataPBB() instanceof PBB_TanahBangunan) {
                PBB_TanahBangunan pbb = (PBB_TanahBangunan) wp.getDataPBB();
                sb.append(pbb.getNop()).append(",")
                        .append(pbb.getLuasTanah()).append(",")
                        .append(pbb.getLuasBangunan()).append(",")
                        .append(pbb.getNjopTanah()).append(",")
                        .append(pbb.getNjopBangunan());
            } else {
                sb.append(",,,,,,");
            }
            sb.append("\n");
        }
        return sb.toString();
    }
}
