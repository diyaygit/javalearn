public class TestMethods {
    public static void main(String[] args) {
        int num1 = 565656;
        int num2= 3475;
        int sumResult = sum(num1, num2); // Call the sum method and store the result
        int productResult = multiply(num1, num2); // Call the multiply method and store the result
        int subtractResult = difference(num1, num2); // Call the difference method and store the result
        System.out.println("The result of " + num1 + " + " + num2 + " is: " + sumResult);
            System.out.println("The result of " + num1 + " * " + num2 + " is: " + productResult);
            System.out.println("The result of " + num1 + " - " + num2 + " is: " + subtractResult);
        }


    public static int sum(int a, int b) {
        return a + b; // Return the sum of a and b
    }

    public static int multiply(int a, int b) {
        return a * b; // Return the product of a and b
    }

    public static int difference(int a, int b) {
        return a - b ; // Return the difference of a and b
    }

} 
