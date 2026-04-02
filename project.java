
import java.util.Scanner;


class Calculator {
    int a, b;

    void getInputs(Scanner sc) {
        System.out.print("Enter first number: ");
        a = sc.nextInt();
        System.out.print("Enter second number: ");
        b = sc.nextInt();
    }
}

class Operations {
    static int add(int a, int b) { 
        return a + b; 
    }
    static int subtract(int a, int b) { 
        return a - b; 
    }
    static int multiply(int a, int b) { 
        return a * b; 
    }
    static double divide(int a, int b) {
        if (b == 0) { 
            System.out.println("Cannot divide by zero!"); 
            return 0; 
        }
        return (double) a / b;
    }
}

class Main {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {

            System.out.println("Choose operation:");
            System.out.println("1. Add  2. Subtract  3. Multiply  4. Divide");
            int choice = sc.nextInt();

            Calculator calc = new Calculator();
            calc.getInputs(sc);

            switch (choice) {
                case 1: System.out.println("Result: " + Operations.add(calc.a, calc.b));      break;
                case 2: System.out.println("Result: " + Operations.subtract(calc.a, calc.b)); break;
                case 3: System.out.println("Result: " + Operations.multiply(calc.a, calc.b)); break;
                case 4: System.out.println("Result: " + Operations.divide(calc.a, calc.b));   break;
                default: System.out.println("Invalid choice!");
            }
        }
    }
}