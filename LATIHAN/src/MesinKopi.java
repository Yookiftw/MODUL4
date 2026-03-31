public class MesinKopi {
    double kopi, air, susu;
//Soal 2
    public void isiUlangBahan(double kopi, double air, double susu){
        this.kopi += kopi;
        this.air += air;
        this.susu += susu;

        System.out.println("Bahan berhasil diisi ulang");
        System.out.println("Kopi saat ini : " + kopi + " gr");
        System.out.println("Air saat ini  : " + air + " ml");
        System.out.println("Susu saat ini : " + susu + " ml");
        
    }

    //Soal 3
    public boolean cekKetersediaanCappuccino(double kopi, double air, double susu){
        if (kopi >= 15 && air >= 50 && susu >= 100){
            System.out.println("Cappuccino dapat dibuat");
            return true;
        } else {
            System.out.println("Cappuccino tidak dapat dibuat");
            return false;
        }
    }

    //Soal 4
    public MesinKopi(){
        this.kopi = 0;
        this.air = 0;
        this.susu = 0;
    }
}