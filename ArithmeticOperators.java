class ArithmeticOperators{

    public static void main(String[] args) {
        int num1 = 10;
        int num2 = 2;
        
        System.out.println(num1 + num2);
        System.out.println(num1 - num2);
        System.out.println(num1 * num2);
        System.out.println(num1 / num2);
        System.out.println(num1 % num2);

        // num1 = num1 + 1 -> is same as num1 += 1 or num1++
        // num1 = num1 - 1 -> is same as num1 -= 1 or num1--

        //num1++; post-Increment
        //++num2; pre-Increment

        int result1 = num1++; // first fetch the value then increment
        int result2 = ++num2; // first increment the value then fetch

        System.out.println(result1);
        System.out.println(result2); 
    }
}