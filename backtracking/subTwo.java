public class subTwo{
    public static void main(String[] args) {
        int arr[]=new int[5];
        changedArr(arr, 0, 1);
        printArr(arr);
    }
    public static void changedArr(int arr[],int i,int val){
        if(i==arr.length){
            printArr(arr);
            return ;
        }
        arr[i]=val;
        changedArr(arr, i+1, val+1);
        arr[i]=arr[i]-2;
    }
    public static void printArr(int arr[]){
        for(int num:arr){
            System.out.print(num);
        }
        System.out.println();
    }
}