package patterns;


public class NumberSquare {
    
    public static void printNumberSquare(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                System.out.print(j + " ");
            }
            System.out.println(); // Next Line
        }
    }

    public static void main(String[] args) {
        int n = 4;
        System.out.println("Number Square of size " + n + ":");
        printNumberSquare(n);
    }
}
