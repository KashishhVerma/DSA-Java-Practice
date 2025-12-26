package practice;

public class converting_LowerCase {
    public static void main(String[] args) {
        for(char ch='A';ch<='Z';ch++){
            System.out.println((char) (ch|32));
        }
    }
}
