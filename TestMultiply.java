public class TestMultiply {
    public static void main(String[] args) {
        int num1 = Integer.parseInt(args[0]); // Get the first command-line argument and convert to integer
        int num2 = Integer.parseInt(args[1]); // Get the second command-line argument and convert to integer
        int result = num1 * num2; // Multiply the two numbers
        System.out.println("The result of " + num1 + " * " + num2 + " is: " + result);
    }
}
