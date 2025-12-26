public class subsets {
    public static void main(String[] args) {
        String str = "abc";
        findSubstring(str, "", 0);
    }
    public static void findSubstring(String str, String ans, int i) {
        if (i == str.length()) {
            if (ans.length() == 0) {
                System.out.println("Null");
            } else {
                System.out.println(ans);
            }
            return;
        }
        // if yess
        findSubstring(str, ans + str.charAt(i), i + 1);
        // if no
        findSubstring(str, ans, i + 1);
    }
}

