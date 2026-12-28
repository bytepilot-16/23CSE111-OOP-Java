public class Main8 {
    public static void main(String[] args) {
        int sum = 0;
        int no = 246;
        int temp = no;
        int len = String.valueOf(no).length();

        for (int i = 1; i <= len; i++) {
            sum = sum + no % 10;
            no = no / 10;
        }
        if (sum % 2 == 0) {
            System.out.println("No is a special no");
        } else {
            System.out.println("No is not a special " + temp);
        }
    }
}
