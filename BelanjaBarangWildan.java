import java.util.Scanner;

public class BelanjaBarangWildan {
    public static void main(String[] args) {
         Scanner input = new Scanner (System.in);
         System.out.println("Masukan Nama Barang");
         String Barang = input.nextLine();
         System.out.println("Harga Barang");
        Double harga = input.nextDouble();

        System.out.println("Masukan Nama Barang2");
        String Barang2 = input.next();
        System.out.println("Harga Barang2");
        Double harga2 = input.nextDouble();

        System.out.println("Nama:"+Barang);
        System.out.println("Harga:"+harga);
        System.out.println("Nama:"+Barang2);
        System.out.println("Harga"+harga2);


    }
}
