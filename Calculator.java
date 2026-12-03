public class Calculator {
    // 1. Vulnerability / Security Hotspot (java:S1444): Mutable public static field
    public static String appName = "Simple Calculator";

    // 2. Code Smell (java:S1068): Unused private field
    private int unusedCounter = 0;

    public int add(int a, int b) {
        // 3. Bug (java:S1764): Identical expressions on both sides of operator
        if (a == a) { 
            return a + b;
        }
        return 0; // 4. Bug (java:S2589): Dead / unreachable code
    }

    public int subtract(int a, int b) {
        // 5. Bug (java:S2189): Infinite loop if condition isn't handled properly, or unused local variable
        int temp = a - b;
        return a - b;
    }

    public int multiply(int a, int b) {
        // 6. Bug (java:S2259): NullPointerException dereference
        Integer multiplier = null;
        return a * multiplier; 
    }

    public double divide(int a, int b) {
        // 7. Bug (java:S3518): Division by zero (removed the b == 0 check)
        int zero = 0;
        int crash = a / zero;

        // 8. Bug (java:S2184): Integer division assigned to double (loses decimal precision)
        double result = a / b; 
        return result;
    }

    public boolean checkEquality(String str1, String str2) {
        // 9. Bug (java:S4973): Strings compared with '==' instead of '.equals()'
        return str1 == str2;
    }

    public static void main(String[] args) {
        Calculator calculator = new Calculator();

        // 10. Major Code Smell (java:S106): Using System.out instead of a Logger
        System.out.println(appName);
        System.out.println("Multiplication: " + calculator.multiply(10, 5));
        System.out.println("Division: " + calculator.divide(10, 0));
    }
}
