package DivideAndConquer;

public class QuickSort {
    public static void main(String[] args) {
        int arr[] = { 1, 6, 3, 8, 25, 19 };
        SortQuick(arr, 0, arr.length - 1);
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }

    public static void SortQuick(int arr[], int start, int end) {
        if (start < end) {
            int pIdx = partition(arr, start, end);
            SortQuick(arr, start, pIdx - 1);
            SortQuick(arr, pIdx + 1, end);
        }
    }

    public static int partition(int arr[], int start, int end) {
        int pivot = arr[end];
        int i = start - 1;
        for (int j = start; j < end; j++) {
            if (arr[j] < pivot) {
                i++;
                int temp = arr[j];
                arr[j] = arr[i];
                arr[i] = temp;
            }
        }
        i++;
        int temp=arr[i];
        arr[i]=arr[end];
        arr[end]=temp;
        return i;
    }
}
