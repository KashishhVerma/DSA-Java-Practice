import java.util.ArrayList;

public class balanceBST {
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
   public static void getIorder(Node root,ArrayList<Integer> inorder){
    if(root==null){
        return;
    }
    getIorder(root.left, inorder);
    inorder.add(root.data);
    getIorder(root.right, inorder);
   }
   public static Node createBSt(ArrayList<Integer> inorder,int st,int end){
    if (st>end) {
        return null;
    }
    int mid=(st+end)/2;
    Node root=new Node(inorder.get(mid));
    root.left=createBSt(inorder, st, mid-1);
   root.right= createBSt(inorder, mid+1, end);
   return root;



   }
    public static Node bstBalanced(Node root){
        ArrayList<Integer> inorder=new ArrayList<>();
        getIorder(root, inorder);
        root=createBSt(inorder, 0, inorder.size()-1);
        return root;
    }
    public static void main(String[] args) {
    Node root=new Node(8);
    root.left=new Node(6);
    root.left.left=new Node(5);
    root.left.left.left=new Node(3);
    root.right=new Node(10);
    root.right.right=new Node(11);
    root.right.right.right=new Node(12);
    root =bstBalanced(root);
    preOrder(root);

    }
}

