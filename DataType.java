class DataType{

    public static void main(String[] args) {
        int a = 2000;   // 4 bytes
        byte b = 127;   // Range is -128 to +127 (1 byte)
        short c = 200;  // 2 bytes
        long d = 5000l;    // 8 bytes
        float e = 5.3f;     // 4 bytes
        double f = 5.3;     // 8 bytes
        char g = 'A';       // 2 bytes (UINCODE -> can take any character of any language)
        boolean h = true; // Just take true and false
    }
}