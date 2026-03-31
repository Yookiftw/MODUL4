import java.util.Scanner;

class Pelanggan {
    String nama, noTelp;
    double saldo;

    public Pelanggan(String nama, String noTelp) {
        this.nama = nama;
        this.noTelp = noTelp;
        this.saldo = 0;
    }

    //Pengisian Dana
    public void Setor(double jumlah) {
        if (jumlah >= 10000) {
            this.saldo += jumlah;
            System.out.println("===== RESI DUITKU =====");
            System.out.println("Berhasil isi saldo: Rp " + jumlah);
            System.out.println("Total saldo saat ini: Rp " + this.saldo);
        } 

        else {
            System.out.println("Minimum setoran senilai Rp 10.000");
        }
    }

    //Pelunasan Tagihan
    public void bayarTagihan(double tagihan) {
        if (this.saldo >= tagihan) {
            this.saldo -= tagihan;
            System.out.println("KONFIRMASI: Pembayaran tagihan sebesar Rp " + tagihan + " BERHASIL.");
        } else {
            System.out.println("KEGAGALAN MUTLAK: Dana tidak mencukupi untuk bayar tagihan Rp " + tagihan);
        }
    }
}