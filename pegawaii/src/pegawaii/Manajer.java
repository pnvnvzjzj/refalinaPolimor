package pegawaii;

public class Manajer extends Pegawaii{
    public int Tunjangan;
    
    @Override
    public void tampilData() {
        super.tampilData();
        System.out.println("TUNJANGAN" + Tunjangan);
    }
}