package test;
public class TestFor {
    public static void main(String[] args) {
        for (int i = 0; i < 5; i++) { // Loop from 0 to 4
           // System.out.println(i); // Print the current iteration number
            
             System.out.println(sum(i, i+1)); // Print the sum of the current iteration number with itself

        }
    }


    public static int sum(int a, int b) {
        return a+b;
    }
}
