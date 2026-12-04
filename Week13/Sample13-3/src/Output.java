public class Output {
    static void display(String title, int value) {
        System.out.printf("%s : %,d Cm\n", title, value);
    }

    static void display(String title, double value) {
        System.out.printf("%s : %,.2f ㎠\n", title, value);
    }
}
