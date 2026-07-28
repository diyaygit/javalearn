public class TestIfElse {
    public static void main(String[] args) {
        int num1 = Integer.parseInt(args[0]); // Get the first command-line argument and convert to integer
        int num2 = Integer.parseInt(args[1]); // Get the second command-line argument and convert to integer
        
        boolean isGreater = num1 > num2; // Check if num1 is greater than num2
        System.out.println("Is " + num1 + " greater than " + num2 + "? " + isGreater);

        if (isGreater) {
            System.out.println(num1 + " is greater than " + num2);
        } else if (num1 < num2) {
            System.out.println(num1 + " is less than " + num2);
        } else {
            System.out.println(num1 + " is equal to " + num2);
        }
    }
}
