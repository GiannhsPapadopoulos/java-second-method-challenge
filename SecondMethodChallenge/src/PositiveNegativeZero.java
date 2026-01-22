public class PositiveNegativeZero {
    public static void main(String[] args) {
        int number = 10;
        checkAge(number);
        checkAge(-10);
        checkAge(0);
    }
    public static void checkAge(int number) {
        if (number > 0) {
            System.out.println("Positive");
        }else if (number < 0) {
            System.out.println("Negative");
        }else {
            System.out.println("Zero");
        }
    }
}
