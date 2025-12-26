package practice;

public class swapping {
    public static void useArithmetic(int a,int b){
        
        a=a+b;
        b=a-b;
        a=a-b;
        System.out.println("a:"+a +",b:"+b);

    }
    public static void useXOR(int a,int b){
        a=a^b;
        b=a^b;
        a=a^b;
        System.out.println("a:"+a +",b:"+b);


    }
    public static void main(String[] args) {
        useArithmetic(5, 6);
        useXOR(7, 8);
    }
}
