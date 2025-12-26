public class get_set {
    public static int gets(int n,int i){
        int bitmask=1<<1;
        if((n & bitmask)==0){
            return 0;
        }else{
            return 1;
        }

    }
    public static int sets(int n,int i){
        int bitmask =i<<i;
        return n|bitmask;
    }
    public static void main(String[] args) {
        System.out.println(sets(5, 2));
    }
}
