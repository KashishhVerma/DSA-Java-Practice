package DivideAndConquer.practice;

public class majorityElement {
    public static void main(String[] args) {
        int arr[] = { 1,2,1,3 };
        System.out.println(majorityElementRec(arr, 0, arr.length - 1));
    }

    public static int majorityElementRec(int arr[], int start, int end) {
        if (start == end) {
            return arr[start];
        }
        int mid = start + (end - start) / 2;
        int left = majorityElementRec(arr, start, mid);
        int right = majorityElementRec(arr, mid + 1, end);
        if (left == right) {
            return left;
        }
        int leftCount = countInRange(arr, left, start, end);
        int rightCount = countInRange(arr, right, start, end);
        return leftCount > rightCount ? left : right;
    }

    public static int countInRange(int arr[], int num, int start, int end) {
        int count = 0;
        for (int i = start; i <= end; i++) {
            if (arr[i] == num) {
                count++;
            }
        }
        return count;
    }

    /*
     * public static int bruteElement(int arr[]){
     * int majorCount=arr.length/2;
     * for (int i = 0; i < arr.length; i++) {
     * int count=0;
     * for (int j = 0; j < arr.length; j++) {
     * if(arr[j]==arr[i]){
     * count++;
     * }
     * }
     * if(count>majorCount){
     * return arr[i];
     * }
     * }
     * return -1;
     * }
     */
}
