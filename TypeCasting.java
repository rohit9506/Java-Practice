class TypeCasting{

    public static void main(String args[]){

        //byte b = 127;
        int a = 12;
        byte b = (byte)a; //Explicit Conversion

        System.out.println(b);

        int c = 2000;
        long l = c; // impilcit Conversion

        System.out.println(l);

        byte n = 10;
        byte m = 30;
        int result = n * m;  // Type Promotion -> it means we are calculating byte and storing it into another dataType

        System.out.println(result);
    }
}