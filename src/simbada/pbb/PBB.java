package simbada.pbb;

public abstract class PBB {

    private String nop;

    public PBB() {
        this.nop = "";
    }

    public PBB(String nop) {
        this.nop = nop;
    }

    public String getNop() {
        return nop;
    }

    public void setNop(String nop) {
        this.nop = nop;
    }

    public abstract double hitungPajak();
}
