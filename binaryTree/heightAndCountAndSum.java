
public class heightAndCountAndSum{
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

    public static int countCal(Node root) {
        if (root == null) {
            return 0;
        }
        int leftCount = countCal(root.left);
        int rightCount = countCal(root.right);
        int totalCount = leftCount + rightCount + 1;
        return totalCount;
    }
    public static int sumCal(Node root){
        if(root==null){
            return 0;
        }
       int leftSum=sumCal(root.left);
       int rightSum=sumCal(root.right);
       int totalSum=leftSum+rightSum+root.data;
       return totalSum;
    }

    public static void main(String[] args) {
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.right.right = new Node(5);
        root.right.left = new Node(6);
        root.left.right = new Node(7);
        System.out.println(heightCal(root));
        System.out.println(countCal(root));
        System.out.println(sumCal(root));

    }
} 
