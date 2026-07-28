public class TestDivide {
    public static void main(String[] args) {
        
        short num1 = Short.parseShort(args[0]); // Get the first command-line argument and convert to short
        short num2 = Short.parseShort(args[1]); // Get the second command-line argument and convert to short
        if (num2 != 0) { // Check for division by zero
            float result = (float) num1 / num2; // Divide the two numbers
            System.out.println("The result of " + num1 + " / " + num2 + " is: " + result);
        } else {
            System.out.println("Error: Division by zero is not allowed.");
        }
    }
}
