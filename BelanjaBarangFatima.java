import java.util.Scanner;

public class BelanjaBarangFatima {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
       
      System.out.println("Masukkan Nama Barang 1: ");
        String namaBarang1 = input.nextLine();

        System.out.println("Masukkan Harga Barang 1: ");
        int hargaBarang1 = input.nextInt();

        System.out.println("Masukkan Nama Barang 2: ");
        String namaBarang2 = input.next();

        System.out.println("Masukkan Harga Barang 2: ");
        int hargaBarang2 = input.nextInt();

        System.out.println("Nama Barang 1: "+namaBarang1);
        System.out.println("Harga Barang 1: "+hargaBarang1);
        System.out.println("Nama Barang 2: "+namaBarang2);
        System.out.println("Harga Barang 2: "+hargaBarang2);
    }
    
}
