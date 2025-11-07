package pegawaii;

public class Programmer extends Pegawaii {
    public int bonus;
    int Bonus;
    
    @Override
    public void tampilData(){
        super.tampilData();
        System.out.println("BONUS" + bonus);
    }
}