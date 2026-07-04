package simbada.pbb;

public class PBB_TanahBangunan extends PBB {

    private double luasTanah;
    private double luasBangunan;
    private double njopTanah;
    private double njopBangunan;

    public PBB_TanahBangunan() {
        super();
        this.luasTanah = 0;
        this.luasBangunan = 0;
        this.njopTanah = 0;
        this.njopBangunan = 0;
    }

    public PBB_TanahBangunan(String nop, double luasTanah, double luasBangunan,
            double njopTanah, double njopBangunan) {
        super(nop);
        this.luasTanah = luasTanah;
        this.luasBangunan = luasBangunan;
        this.njopTanah = njopTanah;
        this.njopBangunan = njopBangunan;
    }

    public double getLuasTanah() {
        return luasTanah;
    }

    public void setLuasTanah(double luasTanah) {
        this.luasTanah = luasTanah;
    }

    public double getLuasBangunan() {
        return luasBangunan;
    }

    public void setLuasBangunan(double luasBangunan) {
        this.luasBangunan = luasBangunan;
    }

    public double getNjopTanah() {
        return njopTanah;
    }

    public void setNjopTanah(double njopTanah) {
        this.njopTanah = njopTanah;
    }

    public double getNjopBangunan() {
        return njopBangunan;
    }

    public void setNjopBangunan(double njopBangunan) {
        this.njopBangunan = njopBangunan;
    }

    @Override
    public double hitungPajak() {
        double totalNJOP = (luasTanah * njopTanah) + (luasBangunan * njopBangunan);
        double njopKP = totalNJOP - 12_000_000;
        if (njopKP < 0) {
            return 0;
        }
        double tarif;
        if (totalNJOP > 1_000_000_000) {
            tarif = 0.003;
        } else {
            tarif = 0.001;
        }
        return njopKP * tarif;
    }
}
