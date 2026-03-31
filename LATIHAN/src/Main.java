public static void main(String[] args) throws Exception {
    // Soal 1
    MesinKopi mesinLobby = new MesinKopi();

    // Soal 2
    mesinLobby.isiUlangBahan(3, 62, 500);

    // Soal 3 
    System.out.println("Apakah bahan cukup? " + mesinLobby.cekKetersediaanCappuccino(15, 20, 50));
}