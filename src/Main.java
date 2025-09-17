import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Calculator c = new Calculator();
        boolean d = true;
        while (d) {
            System.out.println("Enter a number 1-4 or 'Exit' to exit ");
            System.out.println("\n1 - Summary\n2 - Subtraction\n3 - Multiplication\n4 - Division ");
            String input = sc.nextLine();
            if (input.equalsIgnoreCase("exit")) {
                System.out.println("You exited");
                d = false;
            }
            try {
                Calculator.loveHer(input);
                System.out.println("Now enter a number 'A' and a number 'B'");
                System.out.println("A:");
                int a = Integer.parseInt(sc.nextLine());
                System.out.println("B:");
                int b = Integer.parseInt(sc.nextLine());
                System.out.println("Your entered A:" + a + "\nYour entered B:" + b);
                switch (input) {
                    case "1":
                        c.sum(a, b);
                        break;
                    case "2":
                        c.sub(a, b);
                        break;
                    case "3":
                        c.mul(a, b);
                        break;
                    case "4":
                        c.div(a, b);
                        break;
                    default:
                        System.out.println("Invalid input");
                }
            }catch (NumberFormatException e) {
                System.out.println("Invalid input");
            }catch (ArithmeticException e) {
                System.out.println("Invalid input");
            }
        }
        sc.close();
    }
}
