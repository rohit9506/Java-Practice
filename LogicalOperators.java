class LogicalOperators{

    public static void main(String[] args) {
        int x = 10;
        int y = 20;
        int a = 5;
        int b = 15;

        // && -> Short-circuit AND Operator
        // || -> Short-circuit OR Operator

        boolean result1 = (x < y) && (a > b); // If both condition is true then output is true
        boolean result2 = (x < y) || (a > b); // If one condition is true then output is true
        boolean result3 = (x < b) && (a < b);
        boolean result4 = (x > b) || (a > b);

        System.out.println(result1);
        System.out.println(result2);
        System.out.println(result3);
        System.out.println(result4);
        System.out.println(!result1); // ! indicates not -> it means it converts true into false and vice versa
    }
}