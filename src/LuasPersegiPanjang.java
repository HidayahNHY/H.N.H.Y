import java.util.Scanner;

public class LuasPersegiPanjang {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== Program Menghitung Luas Persegi Panjang ===");

        // Input panjang dan lebar
        System.out.print("Masukkan panjang: ");
        double panjang = input.nextDouble();

        System.out.print("Masukkan lebar: ");
        double lebar = input.nextDouble();

        // Proses menghitung luas
        double luas = panjang * lebar;

        // Output hasil
        System.out.println("Luas persegi panjang adalah: " + luas + " satuan luas");

        input.close();
    }
}
