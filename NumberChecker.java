@FunctionalInterface
interface NumberChecker {
    boolean check(int number);

    public static void main(String[] args) {

        NumberChecker isEven = number -> number % 2 == 0;

        System.out.println(isEven.check(10));
    }
}
