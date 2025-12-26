public class even_odd {
    public static void check(int n) {
        int bitask = 1;
        if ((n & bitask) == 0) {
            System.out.println("even");
        } else {
            System.out.println("odd");
        }
    }

    public static void main(String[] args) {
        check(2);
        check(7);
        check(15);
    }

}
