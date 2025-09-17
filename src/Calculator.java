public class Calculator {
    public void sum(int a, int b) {
        System.out.println(a + b);
    }
    public void sub(int a, int b) {
        System.out.println(a - b);
    }
    public void mul(int a, int b) {
        System.out.println(a * b);
    }
    public void div(int a, int b) {
        try {
            System.out.println(a / b);
        }catch (ArithmeticException e) {
            System.out.println("You can't divide by zero");
        }
    }
    public static void loveHer(String str) throws LoveException {
        if (str.equalsIgnoreCase("Mia")) {
            throw new LoveException("Mia detected ❤️ LoveException thrown!");
        }
    }

}
