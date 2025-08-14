import java.util.Scanner;

public class JuraganBuah {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int stokAnggur= 53, stokLeci = 46;
        System.out.println("Stok yang tersedia: stock Anggur: " + stokAnggur + " dan stock Leci: " + stokLeci);
        System.out.println("Masukan Jumalah Anggur yang ingin dibeli: ");
        int Anggur = input.nextInt();
         System.out.println("Masukan Jumalah Leci yang ingin dibeli: ");
         int Leci = input.nextInt();
        double hargaAnggur =14500, hargaLeci=10500;
        double total, bayar, kembalian;

        stokAnggur -= Anggur;
        stokLeci -= Leci;
        total=(Anggur*hargaAnggur)+(Leci*hargaLeci);
        System.out.println("Jumlah Anggur yang dibeli: "+Anggur+" dan Leci: "+Leci);
        System.out.println("Total harga yang harus dibayar: "+total);
        System.out.println("=========");
        System.out.println("Masukan pembayaran: ");
        bayar = input.nextDouble();
        kembalian = bayar - total;
        System.out.println("kembalian anda adalah: " + kembalian);
        System.out.println("=========");
        System.out.println("Stok Anggur sekarang: " + stokAnggur +"dan stok Leci sekarang: " + stokLeci);
    }
}
