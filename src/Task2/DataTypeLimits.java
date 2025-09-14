package Task2;

public class DataTypeLimits {
    public static void main(String[] args) {
        // Eksplorasi batas nilai untuk setiap tipe data
        System.out.println("=== BATAS NILAI TIPE DATA ===");

        // Byte
        byte minByte = Byte.MIN_VALUE;
        byte maxByte = Byte.MAX_VALUE;
        System.out.println("Byte - Min: " + minByte + ", Max: " + maxByte);

        // TODO: Lakukan hal yang sama untuk short, int, long, float, double

        short minshortbytevalue = Byte.MIN_VALUE;
        short maxshortbytevalue = Byte.MAX_VALUE;
        System.out.println("Short - Min: " + minshortbytevalue + ", Max: " + maxshortbytevalue);

        int intminByteValue = Byte.MIN_VALUE;
        int  intmaxByteValue = Byte.MAX_VALUE;
        System.out.println("int - Min: " + intminByteValue + ", Max: " + intmaxByteValue);

        long longminByteValue = Byte.MIN_VALUE;
        long  longmaxByteValue = Byte.MAX_VALUE;
        System.out.println("Long - Min: " + longminByteValue + ", Max: " + longmaxByteValue);

        float floatminByteValue = Byte.MIN_VALUE;
        float  floatmaxByteValue = Byte.MAX_VALUE;
        System.out.println("Float - Min: " + floatminByteValue + ", Max: " + floatmaxByteValue);

        double doubleminByteValue = Byte.MIN_VALUE;
        double  doublemaxByteValue = Byte.MAX_VALUE;
        System.out.println("Double - Min: " + doubleminByteValue + ", Max: " + doublemaxByteValue);




        // Gunakan .MIN_VALUE dan .MAX_VALUE untuk setiap tipe

        // Eksperimen: Coba assign nilai di luar batas
        // byte testByte = 200; // Uncomment dan lihat apa yang terjadi

        // Test dengan operasi yang menyebabkan overflow
        byte result = (byte)(maxByte + 1);
        System.out.println("Overflow byte: " + maxByte + " + 1 = " + result);
        System.out.println("Overflow byte: " + intminByteValue + " + 1 = " + result);
        System.out.println("Overflow byte: " + longminByteValue + " + 1 = " + result);
        System.out.println("Overflow byte: " + floatminByteValue + " + 1 = " + result);
        System.out.println("Overflow byte: " + doubleminByteValue + " + 1 = " + result);
        System.out.println("Overflow byte: " + floatmaxByteValue + " + 1 = " + result);
    }
}
