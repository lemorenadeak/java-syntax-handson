package Task3;

public class TypeCastingExperiment {
    public static void main(String[] args) {
        System.out.println("=== EKSPERIMEN TYPE CASTING ===");

        // 1. Implicit Casting (Widening)
        int intValue = 100;
        long longValue = intValue; // Automatic conversion
        double doubleValue = longValue; // Automatic conversion

        System.out.println("Implicit Casting:");
        System.out.println("int: " + intValue + " -> long: " + longValue + " -> double: " + doubleValue);

        // 2. Explicit Casting (Narrowing) - Tanpa Data Loss
        double preciseValue = 123.2;
        int convertedInt = (int) preciseValue;

        System.out.println("\\nExplicit Casting (no data loss):");
        System.out.println("double: " + preciseValue + " -> int: " + convertedInt);

        // 3. Explicit Casting - Dengan Data Loss
        double decimalValue = 123.789;
        int truncatedInt = (int) decimalValue;

        System.out.println("\\nExplicit Casting (with data loss):");
        System.out.println("double: " + decimalValue + " -> int: " + truncatedInt);

        // 4. Overflow Example
        int largeInt = 300;
        byte overflowByte = (byte) largeInt;

        System.out.println("\\nOverflow Example:");
        System.out.println("int: " + largeInt + " -> byte: " + overflowByte);

        // TODO: Eksperimen dengan kasus-kasus berikut:
        // - Convert long ke int dengan nilai besar
        long exlong = 9234924591231235L;
        int exint =  (int) exlong;
        System.out.println("long: " + exlong + " -> int: " + exint);

        // - Convert float ke int
        float exfloat = 30.9090f;
        int ex2 = (int) exfloat;
        System.out.println("float: " + exfloat + " -> int: " + ex2);

        // - Convert double ke float
        double exdouble = 323234234.141592342324;
        float exfloat2 = (float) exdouble;
        System.out.println("double: " + exdouble + " -> float: " + exfloat2);



        // Analisis kapan terjadi data loss dan kapan tidak
        System.out.println("\n data loss happens when:");
        System.out.println(" - when you convert a number with decimal value to a number that only support whole number"+"\n - it happens when a bigger number convert to a type than can handle smaller number"+"\n - it also happen when a higher precision convert to a lower precision");
        System.out.println("\n no data loss is when:");
        System.out.println("\n - when you convert a whole number to a type that supports number with decimal value"+"\n - when you conver a smaller number to a type that support a bigger value number");




    }
}
