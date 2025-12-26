public class classr {
   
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
    static class Info{
        boolean isBst;
        int size;
        int min;
        int max;
        public Info(boolean isBst,int size,int min,int max){
            this.isBst=isBst;
            this.size=size;
            this.min=min;
            this.max=max;
        }
    }
    public static int maxBST=0;
    public static Info largestBST(Node root){
        if (root==null) {
            return new Info(true, 0, Integer.MAX_VALUE, Integer.MIN_VALUE);
        }
        Info leftInfo=largestBST(root.left);
        
        Info rightInfo=largetBST(root.right);
        int size=leftInfo.size+rightInfo.size+1;
        int min=Math.min(root.data, Math.min(leftInfo.min,rightInfo.min));
        int max=Math.max(root.data, Math.min(leftInfo.max,rightInfo.max));
        if(root.data<=leftInfo.max || root.data>=rightInfo.min){
            return new Info(false, size, min, max);
        }
        if(leftInfo.isBst && rightInfo.isBst){
            maxBST =Math.max(maxBST, size);
            new Info(true, size, min, max);
        }
        return new Info(false, size, min, max);


    }

    public static Info largetBST(Node root)
     public static void main(String[] args) {
    Node root=new Node(8);
    root.left=new Node(6);
    root.left.left=new Node(5);
    root.left.left.left=new Node(3);
    root.right=new Node(10);
    root.right.right=new Node(5);
    root.right.right.right=new Node(12);
 

    }
}
