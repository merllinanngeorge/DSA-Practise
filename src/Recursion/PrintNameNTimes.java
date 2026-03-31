package Recursion;

public class PrintNameNTimes {

    public static void printName(int n) {
        if (n == 0)
            return;
        else {
            System.out.println("Merllin - "+n);
            n--;
            printName(n);
        }
    }

    public static void main(String[] args) {
        printName(5);
    }
}
