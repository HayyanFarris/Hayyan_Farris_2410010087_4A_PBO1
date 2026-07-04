package simbada.pbb;

public class WajibPajak extends Penduduk {

    private String npwp;
    private PBB dataPBB;

    public WajibPajak() {
        super();
        this.npwp = "";
        this.dataPBB = null;
    }

    public WajibPajak(String nik, String nama, String alamat, String npwp) {
        super(nik, nama, alamat);
        this.npwp = npwp;
        this.dataPBB = null;
    }

    public String getNpwp() {
        return npwp;
    }

    public void setNpwp(String npwp) {
        this.npwp = npwp;
    }

    public PBB getDataPBB() {
        return dataPBB;
    }

    public void setDataPBB(PBB dataPBB) {
        this.dataPBB = dataPBB;
    }

    public double hitungPajak(double penghasilan) {
        double pajak = 0;
        if (penghasilan > 500_000_000) {
            pajak = penghasilan * 0.30;
        } else if (penghasilan > 250_000_000) {
            pajak = penghasilan * 0.15;
        } else {
            pajak = penghasilan * 0.05;
        }
        return pajak;
    }
}
