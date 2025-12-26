package DivideAndConquer;

public class MergeSort {
    public static void main(String[] args) {
        int arr[] = { 4 };
        sortMerge(arr, 0, arr.length - 1);
        printArr(arr);
    }

    public static void printArr(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }

    public static void sortMerge(int arr[], int start, int end) {
        if (start >= end) {
            return;
        }
        int mid = start + (end - start) / 2;
        sortMerge(arr, start, mid);
        sortMerge(arr, mid + 1, end);
        merge(arr, start, mid, end);

    }

    public static void merge(int arr[], int start, int mid, int end) {
        int temp[] = new int[end - start + 1];
        int i = start;
        int j = mid+1;
        int k = 0;
        while (i <= mid && j <= end) {
            if (arr[i] < arr[j]) {
                temp[k] = arr[i];
                i++;
            } else {
                temp[k] = arr[j];
                j++;
            }
            k++;
        }
        while (i <= mid) {
            temp[k] = arr[i];
            i++;
            k++;
        }
        while (j <= end) {
            temp[k] = arr[j];
            j++;
            k++;

        }
        for (int t = 0,a=start  ; t<temp.length; t++,a++) {
            arr[a] = temp[t];
        }
    }
}
