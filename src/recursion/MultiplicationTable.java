package recursion;


public class MultiplicationTable {

    public static void printTable(int multiplier, int num) {
        // Base case
        if (multiplier > 10) {
            return;
        }
        
        System.out.println(num + " * " + multiplier + " = " + (num * multiplier));
        
        // Recursive call
        printTable(multiplier + 1, num);
    }

    public static void main(String[] args) {
        int num = 7;
        
        System.out.println("Multiplication Table of " + num + ":");
        printTable(1, num);
    }
}
