public class CalculatorTest {
    public static void main(String[] args) {
        assert Calculator.add(2, 3) == 5 : "Addition failed";
        assert Calculator.subtract(10, 4) == 6 : "Subtraction failed";
        assert Calculator.multiply(6, 7) == 42 : "Multiplication failed";
        assert Calculator.divide(20, 5) == 4 : "Division failed";

        try {
            Calculator.divide(10, 0);
            throw new AssertionError("Division by zero should fail");
        } catch (IllegalArgumentException expected) {
            // expected
        }

        System.out.println("All calculator tests passed.");
    }
}
