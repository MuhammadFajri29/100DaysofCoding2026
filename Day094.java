import java.util.Scanner;

public class Days94 {
    static int tambah(int a, int b) {
        return a + b;
    }
    static int kurang(int a, int b) {
        return a - b;
    }
    static int kali(int a, int b) {
        return a * b;
    }
    static int bagi(int a, int b) {
        if(b == 0) {
            System.out.println("Peringatan: pembagian dengan nol!");
            return 0;
        }
        return a / b;
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Masukkan angka a: ");
        int x = in.nextInt();
        System.out.print("Masukkan angka b: ");
        int y = in.nextInt();

        int hasilTambah = tambah(x, y);
        int hasilKurang = kurang(x, y);
        int hasilKali = kali(x, y);
        int hasilBagi = bagi(x, y);

        System.out.println("\n=== HASIL ===");
        System.out.println(x + " + " + y + " = " + hasilTambah);
        System.out.println(x + " - " + y + " = " + hasilKurang);
        System.out.println(x + " * " + y + " = " + hasilKali);
        System.out.println(x + " / " + y + " = " + hasilBagi);

        in.close();
    }    
}
