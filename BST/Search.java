public class Search {
    static class Node {

        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }
    public static boolean searchBST(Node root,int key){
        if(root==null){
            return false;
        }
        if(key==root.data){
            return true;
        }
        if(key>root.data){
          return  searchBST(root.right, key);
        }
        else{
           return  searchBST(root.left, key);
        }

    }

    public static void main(String[] args) {
        int values[] = { 5, 1, 3, 4, 2, 7 };
        Node root = null;
       if(searchBST(root, 72)){
        System.out.println("found");
       }else{
        System.out.println("not found");
       }

    }
}
