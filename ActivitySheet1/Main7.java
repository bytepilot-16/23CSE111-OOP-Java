public class Main7 {
    public static void main(String[] args) {
        int count = 0;
        int no = 21;
        for (int i = 1; i <= no; i++) {
            if (i % 2 == 0) {
                count += i;
            }
        }
        System.out.println("Count = " + count);
    }
}
