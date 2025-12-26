public class diameter {
    static class Node {
        int data;
        Node left, right;

        public Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;

        }

    }

    public static int heightCal(Node root) {
        if (root == null) {
            return 0;
        }
        int lh = heightCal(root.left);
        int rh = heightCal(root.right);
        int rooth = Math.max(lh, rh) + 1;
        return rooth;
    }
    public static int diameterCal(Node root){
        if(root==null){
            return 0;
        }
        int leftD=diameterCal(root.left);
        int leftH=heightCal(root.left);
        int rightD=diameterCal(root.right);
        int rightH=heightCal(root.right);

        int rootD=leftH+rightH+1;
       return Math.max(rootD,Math.max(leftD,rightD)); 
    }
 ///////////////////////////////////////////////////////////////   
 static class  Info {
    int dm;
    int ht;
    public Info(int dm,int ht){
    this.dm=dm;
    this.ht=ht;
 }
    
 }  
    public static Info diameterCal2(Node root){ 
       if(root==null){
        return new Info(0, 0);
       }
        Info leftInfo=diameterCal2(root.left);
      
        Info rightInfo=diameterCal2(root.right);
       
        int dm=Math.max(Math.max(leftInfo.dm,rightInfo.dm),leftInfo.ht+rightInfo.ht);
        int ht=Math.max(leftInfo.ht,rightInfo.ht)+1;
        return new Info(dm, ht);
       
    }
    public static void main(String[] args) {
         Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.right.right = new Node(5);
        root.right.left = new Node(6);
        root.left.right = new Node(7);
        System.out.println(diameterCal2(root));
    }
}
