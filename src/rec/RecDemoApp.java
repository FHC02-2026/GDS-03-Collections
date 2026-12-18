package rec;

public class RecDemoApp {
    public static void main(String[] args) {

        System.out.println("factorial(1) = " + factorial(1));
        System.out.println("factorial(2) = " + factorial(2));
        System.out.println("factorial(5) = " + factorial(5));
        System.out.println("factorial(10) = " + factorial(10));
        System.out.println("factorial(10) = " + factorial(15));

        System.out.println("power(5, 0) = " + power(5, 0));
        System.out.println("power(5, 1) = " + power(5, 1));
        System.out.println("power(5, 2) = " + power(5, 2));
        System.out.println("power(5, 3) = " + power(5, 3));
        System.out.println("power(5, 5) = " + power(5, 5));
    }

    public static int factorial(int number) {
        if (number <= 1) // Abbruchbedingung
            return 1;

        return number * factorial(number - 1);
    }

    public static int power(int base, int exponent) {
        if (exponent == 0)
            return 1;
        if (exponent == 1)
            return base;

        return base * power(base, exponent - 1);
    }
}
