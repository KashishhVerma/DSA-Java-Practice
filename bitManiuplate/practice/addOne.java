package practice;
import java.util.*;

public class addOne {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter:");
        int num=sc.nextInt();
        int result=-(~num);
        System.out.println(result);
    }
}
