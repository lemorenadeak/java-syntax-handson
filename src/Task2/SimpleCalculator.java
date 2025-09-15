package Task2;

import java.util.Scanner;

public class SimpleCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== KALKULATOR SEDERHANA ===");

        // Input dua angka
        System.out.print("Masukkan angka pertama: ");
        int angka1 = scanner.nextInt();

        System.out.print("Masukkan angka kedua: ");
        int angka2 = scanner.nextInt();

        // Hitung dan tampilkan hasil operasi matematika
        // TODO: Implementasikan operasi berikut:
       int addition = angka1 + angka2;
       int subtraction = angka1 - angka2;
       int multiplication = angka1 * angka2;
       int division = angka1 / angka2;
      int modulo = angka1 % angka2;

        // - Penjumlahan
        // - Pengurangan
        // - Perkalian
        // - Pembagian (perhatikan pembagian dengan nol)
        // - Modulus/sisa bagi

        // Tampilkan hasil dengan format yang rapi
        System.out.println("\\n=== HASIL PERHITUNGAN ===");
        System.out.print( "\n"+ angka1 + " + " + angka2 + "=" +addition);
        System.out.print("\n"+angka1 + " - " + angka2 + "=" +subtraction);
        System.out.print("\n"+angka1 + " x " + angka2 + "=" +multiplication);
        System.out.print("\n"+angka1 + " / " + angka2 + "=" +division);
        System.out.print("\n"+angka1 + " % " + angka2 + "=" +modulo);
        // Implementasi di sini...

        scanner.close();
    }
}

