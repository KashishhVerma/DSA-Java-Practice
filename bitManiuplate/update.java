public class update {
    public static int cleat(int n, int i) {
        int bitmask = (~0) << i;
        return n & bitmask;
    }

    public static int clearRange(int n, int i, int j) {
        int a = ((~0) << (j + 1));
        int b = (1 << i) - 1;
        int bitmask = a | b;
        return n & bitmask;
    }

    public static boolean power(int n) {
        return (n & (n - 1)) == 0;
    }

    public static int countBit(int n) {
        int count = 0;
        while (n > 0) {
            if ((n & 1) != 0) {
                count++;
            }
            n = n >> 1;
        }
        return count;
    }

    public static int fastExpo(int a, int n) {
        int ans = 1;
        while (n > 0) {
            if ((n & 1) != 0) {
                ans = ans * a;
            }
            a = a * a;
            n = n >> 1;
        }
        return ans;
    }

    public static void main(String[] args) {
        // System.out.println(cleat(15, 2));
        // System.out.println(clearRange(10, 2, 4));
        // System.out.println(power(8));
        // System.out.println(power(19));
        // System.out.println(countBit(10));
        System.out.println(fastExpo(3, 5));

    }
}
