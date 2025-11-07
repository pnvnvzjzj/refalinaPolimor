package pegawaii;

public class Main {
    public static void main(String[] args) {
        Pegawaii p = new Pegawaii();
        p = new Programmer();//ini yang disebut polimorfisme
        p = new Manajer();//ini yang disebut polimorfisme
        
        Manajer m = new Manajer();
        m.gajiPokok  =  10000;
        m.nama = "Sahroni";
        m.Tunjangan  =  5000;
        p = m;//ini yang disebut polimorfisme
        p.tampilData();
        
        m.tampilData();
        Pegawaii[] arrPeg = new Pegawaii[3];
        Programmer pr = new Programmer();
        pr.nama = "kuskus";pr.gajiPokok = 10000;pr.Bonus=120000;
        arrPeg[0] = p;
        arrPeg[1] = m;
        arrPeg[2] = new Programmer();
        arrPeg[0].tampilData();
        arrPeg[1].tampilData();
        
        hitungGajiTotal(m);
        hitungGajiTotal(pr);
    }
    public static void hitungGajiTotal(Pegawaii p){
    
        if(p instanceof Programmer){
            Programmer prog = (Programmer)p;
            int gajiTot = prog.bonus+prog.gajiPokok;
            System.out.println("Gaji Total Programmer =" +gajiTot);
        }else if(p instanceof Manajer){
            Manajer man = (Manajer)p;
            int gajiTot = man.Tunjangan+man.gajiPokok;
            System.out.println("Gaji Total Manajer =" + gajiTot);
        }
    }
}