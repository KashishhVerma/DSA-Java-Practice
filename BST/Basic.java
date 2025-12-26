import java.util.*;

public class Basic {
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

    /////////////////////////////////////////////////
    public static Node insert(Node root, int value) {
        if (root == null) {
            root = new Node(value);
            return root;
        }
        if (root.data > value) {
            root.left = insert(root.left, value);
        } else {
            root.right = insert(root.right, value);
        }
        return root;

    }

    ////////////////////////////////////////////////////
    public static void inorder(Node root) {
        if (root == null) {
            return;
        }
        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }

    ////////////////////////////////////////////////
    public static boolean searchBST(Node root, int key) {
        if (root == null) {
            return false;
        }
        if (key == root.data) {
            return true;
        }
        if (key > root.data) {
            return searchBST(root.right, key);
        } else {
            return searchBST(root.left, key);
        }

    }
    ////////////////////////////////////////

    public static Node delete(Node root, int val) {
        if (root.data < val) {
            root.right = delete(root.right, val);
        } else if (root.data > val) {
            root.left = delete(root.left, val);
        } else {
            // leaf node
            if (root.left == null && root.right == null) {
                return null;
            }
            // single child
            if (root.left == null) {
                return root.right;
            } else if (root.right == null) {
                return root.left;
            }
            // both child
            Node IS = findInorderSuccessor(root.right);
            root.data = IS.data;
            root.right = delete(root.right, IS.data);

        }
        return root;
    }

    public static Node findInorderSuccessor(Node root) {
        while (root.left != null) {
            root = root.left;
        }
        return root;
    }

    ///////////////////////////////////////////////
    public static void printInRange(Node root, int n1, int n2) {
        if (root == null) {
            return;
        }
        if (root.data >= n1 && root.data <= n2) {
            printInRange(root.left, n1, n2);
            System.out.print(root.data + " ");
            printInRange(root.right, n1, n2);
        } else if (root.data > n1) {
            printInRange(root.left, n1, n2);
        } else {
            printInRange(root.right, n1, n2);
        }
    }

    ////////////////////////////////////////////////////////
    public static void pathRoot(Node root, ArrayList<Integer> path) {
        if (root == null) {
            return;
        }
        if (root.left == null & root.right == null) {
            printPath(path);
        }
        path.add(root.data);
        pathRoot(root.left, path);
        pathRoot(root.right, path);
        path.remove(path.size() - 1);

    }

    public static void printPath(ArrayList<Integer> path) {
        for (int i = 0; i < path.size(); i++) {
            System.out.print(path.get(i) + "->");
        }
        System.out.println("NULL");
    }

    ////////////////////////////////////////////////////
    ///
    public static boolean validBst(Node root, Node min, Node max) {
        if (root == null) {
            return true;
        }
        if (min != null && root.data <= min.data) {
            return false;
        } else if (max != null && root.data >= max.data) {
            return false;
        }
        return validBst(root.left, min, root) && validBst(root.right, root, max);

    }

    /////////////////////////////////////////////////
    public static Node mirror(Node root) {
        if (root == null) {
            return null;
        }
        Node left = mirror(root.left);
        Node right = mirror(root.right);
        root.left = right;
        root.right = left;
        return root;
    }

    public static void main(String[] args) {
        int values[] = { 8, 15, 3, 1, 4, 6, 10, 11, 14 };
        Node root = null;
        for (int i = 0; i < values.length; i++) {
            root = insert(root, values[i]);
        }
        inorder(root);
        System.out.println();

        // if (searchBST(root, 2)) {
        // System.out.println("found");
        // } else {
        // System.out.println("not found");
        // }
        // root= delete(root, 6);
        // System.out.println();
        // inorder(root);
        // printInRange(root, 5, 12);
        // pathRoot(root, new ArrayList<>());
        // if (validBst(root, null, null)) {
        //     System.out.println("Valid");
        // } else {
        //     System.out.println("not valid");
        // }
        mirror(root);
         inorder(root);
    }
}
