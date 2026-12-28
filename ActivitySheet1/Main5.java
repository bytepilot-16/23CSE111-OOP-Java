public class Main5 {
    public static void main(String[] args) {
        int no1 = 2;
        int no2 = 5;
        int no3 = 9;

        if (no1 >= no2 && no1 >= no3) {
            System.out.println(no1 + " is the largest no");
        } else if (no2 >= no1 && no2 >= no3) {
            System.out.println(no2 + " is the largest no");
        } else {
            System.out.println(no3 + " is the largest no");
        }
    }
}
