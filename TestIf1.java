public class TestIf1 {      
    public static void main(String[] args) {
        int num1 = Integer.parseInt(args[0]); // Get the first command-line argument and convert to integer
        int num2 = Integer.parseInt(args[1]); // Get the second command-line argument and convert to integer
        int num3 = num1 + num2; // Add the two numbers

        if (num3 > 100) {
            System.out.println(num3 + " is greater than " + 100);
        } else {
            System.out.println(num3 + " is lesser than or equal to " + 100);
            
        }
    }
}