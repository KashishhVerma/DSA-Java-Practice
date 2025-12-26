public class sortArrBST {
    static class Node {
        int data;
        Node left;
        Node right;
        public Node(int data){
            this.data=data;
            this.left=null;
            this.right=null;
        }
        
    }
    public static void preOrder(Node root) {
        if(root==null){
            return ;
        }
        System.out.print(root.data+" ");
        preOrder(root.left);
        preOrder(root.right);
    }
    public static Node createSortArrBST(int arr[],int strt,int end){
        if(end<strt){
            return null;


        }
        int mid=(strt+end)/2;
        Node root=new Node(arr[mid]);
       root.left= createSortArrBST(arr, strt, mid-1);
        root.right=createSortArrBST(arr, mid+1, end);
        return root;
    }
    public static void main(String[] args) {
        int arr[]={3,5,6,8,10,11,12};
        Node root=createSortArrBST(arr, 0, arr.length-1);
        preOrder(root);
    }
}
