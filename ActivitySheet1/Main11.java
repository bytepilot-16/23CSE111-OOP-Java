public class Main11 {
    public static void main(String[] args) {
        System.out.println("1. Add");
        System.out.println("2. Subtract");
        System.out.println("3. Multiply");
        System.out.println("4. Divide");

        int choice = 1;
        double no1 = 10;
        double no2 = 5;

        if (choice == 1) {
            System.out.println("Result = " + (no1 + no2));
        } else if (choice == 2) {
            System.out.println("Result = " + (no1 - no2));
        } else if (choice == 3) {
            System.out.println("Result = " + (no1 * no2));
        } else if (choice == 4) {
            if (no2 != 0) {
                System.out.println("Result = " + (no1 / no2));
            } else {
                System.out.println("Cannot divide by zero");
            }
        } else {
            System.out.println("Invalid choice");
        }
    }
}
