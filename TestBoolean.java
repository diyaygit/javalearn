public class TestBoolean {
    public static void main(String[] args) {
        boolean value1 = Integer.parseInt(args[0]) == 25; // Get the first command-line argument and convert to boolean
        System.out.println("The result of " + args[0] + " == 25 is: " + value1); 
    }
}
