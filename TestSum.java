import test.TestFor;

public class TestSum {
    public static void main(String[] args) {
        int num1 = Integer.parseInt(args[0]); // Get the first command-line argument and convert to integer
        int num2= Integer.parseInt(args[1]); // Get the second command-line argument and covert to integer



        //int result = num1 + num2; // Add the two numbers

        int result = test.TestFor.sum(num1, num2);

        System.out.println("The result of " + num1 + " + " + num2 + " is: " + result);
    }
}