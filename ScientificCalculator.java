import java.util.*;
public class ScientificCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;
        double a=0, b=0;
        do {
            System.out.println("scientific Calculator");
            System.out.println("1. Addition");
            System.out.println("2. Subtraction");
            System.out.println("3. Multiplication");
            System.out.println("4. Division");
            System.out.println("5. Power");
            System.out.println("7. Sine (in radians)");
            System.out.println("8. Cosine (in radians)");
            System.out.println("9. Tangent (in radians)");
            System.out.println("10. Log (base 10)");
            System.out.println("0. Exit");
            System.out.println("Enter your choice");
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.println("Enter two numbers");
                    a = sc.nextDouble() ; b = sc.nextDouble();
                    System.out.println("Result = " + (a + b));
                    break;
                       
                case 2:
                    System.out.println("Enter two numbers");
                    a = sc.nextDouble() ; b = sc.nextDouble();
                    System.out.println("Result = " + (a - b));
                    break;
            
                case 3:
                    System.out.println("Enter two numbers");
                    a = sc.nextDouble() ; b = sc.nextDouble();
                    System.out.println("Result = " + (a * b));
                    break;
                
                case 4:
                    System.out.println("Enter two numbers");
                    a = sc.nextDouble() ; b = sc.nextDouble();
                    System.out.println("Result = " + (a / b));
                    break;
                
                case 5:
                    System.out.println("Enter two numbers");
                     a = sc.nextDouble() ; b = sc.nextDouble();
                    System.out.println("Result = " + Math.pow(a, b));
                    break;
                
                case 6:
                    System.out.println("Enter two numbers");
                     a = sc.nextDouble() ; b = sc.nextDouble();
                    System.out.println("Result = " + (a % b));
                    break;
                
                case 7:
                    System.out.println("Enter angle in radians: ");
                    a = sc.nextDouble();
                    System.out.println("Result = " + Math.sin(a));
                    break;
            
                case 8:
                    System.out.println("Enter angle in radians: ");
                    a = sc.nextDouble();
                    System.out.println("Result = " + Math.cos(a));
                    break;
                case 9:
                    System.out.println("Enter angle in radians: ");
                    a = sc.nextDouble();
                    System.out.println("Result = " + Math.tan(a));
                    break;
                case 10:
                    System.out.println("Enter number: ");
                    a = sc.nextDouble();
                    System.out.println("Result = " + Math.log10(a));
                    break;
                case 0:
                    System.out.println("Calculator Closed.");
                    break;
                default:
                    System.out.println("Invalid choice!");
                    break;
            }
        } while (choice != 0);

        sc.close();
    }
}