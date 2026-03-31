import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        //pendaftaran Anton
        System.out.print("Masukkan Nama: ");
        String nama = in.nextLine();
        System.out.print("Masukkan No HP: ");
        String hp = in.nextLine();
        
        Pelanggan user = new Pelanggan(nama, hp);

        //setor 50.000
        user.Setor(50000);

        //coba bayar listrik 60.000 
        user.bayarTagihan(60000);

        //setor lagi 20.000
        user.Setor(20000);

        //coba bayar lagi tagihan yang sama 
        user.bayarTagihan(60000);

        //tampilkan sisa saldo
        System.out.println("\nSisa saldo akhir " + user.nama + ": Rp " + user.saldo);
        
        in.close();
    }
}