package DivideAndConquer;

public class ghgQuickSort {
    public static void main(String[] args) {
        int arr[] = { 13, 5, 2, 7, 29, 3 };
        SortQuick(arr, 0, arr.length - 1);
        printArr(arr);
    }

    public static void SortQuick(int arr[], int start, int end) {
        if (start >= end) {
            return;
        }
        int pIdx = partition(arr, start, end);
        SortQuick(arr, start, pIdx - 1);
        SortQuick(arr, pIdx + 1, end);
    }

    public static int partition(int arr[], int start, int end) {
        int pivot = arr[end];
        int i = start - 1;
        for (int j = start; j < end; j++) {
            if (arr[j] <= pivot) {
                i++;
                int temp = arr[j];
                arr[j] = arr[i];
                arr[i] = temp;
            }
        }
        i++;
        int temp = pivot;
        arr[end] = arr[i];
        arr[i] = temp;
        return i;
    }

    public static void printArr(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+" ");
        }
    }
}
