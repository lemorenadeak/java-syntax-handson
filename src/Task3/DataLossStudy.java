package Task3;

public class DataLossStudy {
    public static void main(String[] args) {
        System.out.println("=== STUDI KASUS DATA LOSS ===");

        // Kasus 1: Sistem Penilaian
        System.out.println("1. Sistem Penilaian:");
        double nilaiAsli = 87.65;
        int nilaiHuruf = (int) nilaiAsli; // Data loss!

        System.out.println("Nilai asli: " + nilaiAsli);
        System.out.println("Nilai setelah casting ke int: " + nilaiHuruf);
        System.out.println("Data yang hilang: " + (nilaiAsli - nilaiHuruf));

        // Kasus 2: Populasi Negara
        System.out.println("\n2. Data Populasi:");
        long populasiIndonesia = 273_523_615L; // 273 juta+
        int populasiInt = (int) populasiIndonesia; // Overflow!

        System.out.println("Populasi asli (long): " + populasiIndonesia);
        System.out.println("Populasi setelah casting ke int: " + populasiInt);

        // TODO: Buat 3 skenario lagi yang mendemonstrasikan data loss:
        // - Konversi mata uang (rupiah ke dollar dengan presisi)
        double idr = 900000;
        int dolla = (int)(idr /16416.00);
        System.out.println("\n3. Rupiah to dollar");
        System.out.println(idr+ "IDR" + "=" + dolla + "USD");
        System.out.println("upon converting with int the cent on dollar the carry on");

        // - Pengukusran jarak GPS
        double jrk = 523731682.83915037;
        System.out.println("\n4. jarak" + "=" + jrk +"cm");
        float jrf = (float) jrk;
        System.out.println("jarak when you swich to float" + "=" + jrf + "cm");




        // - Perhitungan waktu dengan milidetik
        long ms = 7430400000L;
        System.out.println("\n5. milliseconds when put in long = " + ms + "ms");
        int mss = (int) ms;
        System.out.println("milliseconds when put in int = " + mss + "ms");


    }
}

