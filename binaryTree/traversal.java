import java.util.LinkedList;
import java.util.Queue;

public class traversal {
    static class Node{
        int data;
        Node left;
        Node right;
        Node(int data){
            this.data=data;
            this.left=null;
            this.right=null;
        }
    }
    static class BinaryTrees {
        static int idx=-1;
    
        public static Node buldTree(int nodes[]){
            idx++;
            if(nodes[idx]==-1){
                return null;
            }
            Node newNode= new Node(nodes[idx]);
            newNode.left=buldTree(nodes);
            newNode.right=buldTree(nodes);

            return newNode;

        }
        public static void preOrderPrint(Node root) {
            if(root==null){
                return;
            }
            System.out.print(root.data+" ");
            preOrderPrint(root.left);
            preOrderPrint(root.right);
        }
      
        public static void inOrderPrint(Node root){
           
            if(root==null){
                return;
            }
            inOrderPrint(root.left);
            System.out.print(root.data+" ");
            inOrderPrint(root.right);
           
        }
        public static void postOrderPrint(Node root){
            if(root==null){
                return;
            }
            postOrderPrint(root.left);
            postOrderPrint(root.right);
            System.out.print(root.data+" ");
        }
        public static void levelOrder(Node root){
            if(root==null){
                return;
            }
            Queue<Node> q=new LinkedList<>();
            q.add(root);
            q.add(null);
            while (!q.isEmpty()) {
                Node currNode=q.remove();
                if(currNode==null){
                    System.out.println();
                    if(q.isEmpty()){
                        break; 
                    }else{
                        q.add(null);
                    }
                }else{
                    System.out.print(currNode.data+" ");
                    if(currNode.left!=null){
                    q.add(currNode.left);
                    }
                    if(currNode.right!=null){
                    q.add(currNode.right);
                    }
                }
            }
        }

    }
    public static void main(String[] args) {
        int nodes[] = { 1, 2, 4, -1, -1, 5, -1, -1, 3, -1, 6, -1, -1 };
        BinaryTrees tree=new BinaryTrees();
        Node root=tree.buldTree(nodes);
    //    tree.preOrderPrint(root);
    //    tree.inOrderPrint(root);
    //    tree.postOrderPrint(root);
    tree.levelOrder(root);

    }
}