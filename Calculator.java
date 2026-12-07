
import java.util.logging.Logger;

public class Calculator {

    // 1. Fixed: Use private static final for application name
    private static final String APP_NAME = "Simple Calculator";

    // Removed unused private field (java:S1068)

    public int add(int a, int b) {
        // 2. Fixed: Removed unnecessary condition (java:S1764)
        return a + b;
    }

    public int subtract(int a, int b) {
        // 3. Fixed: Removed unused local variable
        return a - b;
    }

    public int multiply(int a, int b) {
        // 4. Fixed: Removed null Integer dereference (java:S2259)
        return a * b;
    }

    public double divide(int a, int b) {
        // 5. Fixed: Added division-by-zero validation
        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero");
        }

        // 6. Fixed: Convert to double before division
        return (double) a / b;
    }

    public boolean checkEquality(String str1, String str2) {
        // 7. Fixed: Use equals() instead of ==
        return java.util.Objects.equals(str1, str2);
    }

    public static void main(String[] args) {

        // 8. Fixed: Use Logger instead of System.out
        Logger logger = Logger.getLogger(Calculator.class.getName());

        Calculator calculator = new Calculator();

        logger.info(APP_NAME);

        logger.info("Addition: " + calculator.add(10, 5));
        logger.info("Subtraction: " + calculator.subtract(10, 5));
        logger.info("Multiplication: " + calculator.multiply(10, 5));

        try {
            logger.info("Division: " + calculator.divide(10, 2));
        } catch (ArithmeticException e) {
            logger.warning(e.getMessage());
        }

        logger.info("Equality: " +
                calculator.checkEquality("Java", "Java"));
    }
}
