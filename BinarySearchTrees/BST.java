package BinarySearchTrees;
import java.util.*;
//search is BST is O(H), H is height of tree\

public class BST {
    static class Node{
        int val;
        Node left;
        Node right;

        Node(int val){
            this.val=val;
        }
    }

    public static void inorder(Node root){
        if(root==null){
            return;
        }

        inorder(root.left);
        System.out.print(root.val+" ");
        inorder(root.right);
    }

    public static Node build(Node root,int val){
        if(root==null){
            root=new Node(val);
            return root;
        }

        if(root.val>val){
            root.left= build(root.left, val);
        }else{
            root.right=build(root.right, val);
        }
        return root;
    }

    public static boolean search(Node root,int key){
        if(root==null){
            return false;
        }
        if(root.val==key){
            return true;
        }
        

        if(root.val>key){
            return search(root.left, key);
        }else{
            return search(root.right, key);
        }

    }
    //deleteing a node requires us to find out the inorder successor
    //inorder successor in bst is the left most node in the right subtree
    //  of the node whose inorder successor is being found out

    //delete node function
    //public static Node delete(Node root, int key){
        
    //}

    //print in range function
    public static void printInRange(Node root, int k1,int k2){
        if(root==null){
            return;
        }
        if(root.val >= k1 && root.val <= k2){
            printInRange(root.left, k1, k2);
            System.out.print(root.val+" ");
            printInRange(root.right, k1, k2);
        }
        else if(root.val>k2){
            printInRange(root.left, k1, k2);
        }else{
            printInRange(root.right, k1, k2);
        }
    }

    //validate bst, 
        public static boolean isValid(Node root,Node min, Node max){
            if(root==null){
                return true;
            }

            if(min!=null && root.val<= min.val){
                return false;
            }else if(max!=null && root.val>=max.val){
                return false;
            }

            return isValid(root.left, min, root) && isValid(root.right, root, max);
        }

        //mirror A bst

        public static Node mirror(Node root){//O(n) as we go to each node in the tree recursively

            if(root==null){
                return null;
            }
            
            Node leftMirror= mirror(root.left);
            Node rightMirror= mirror(root.right);
            root.left=rightMirror;
            root.right=leftMirror;

            return root;
        }

        //sorted array to Balanced BST(minimum height)

        public static Node balancedBST(int[] arr,int start, int end){
            if(start==end){
                return new Node(arr[start]);
            }
            int mid= (start+end)/2;
            Node roott=new Node(arr[mid]);
            Node leftNode= balancedBST(arr, start, mid-1);
            Node rightNode= balancedBST(arr, mid+1, end);
            roott.left=leftNode;
            roott.right=rightNode;

            return roott;
            
        }

        public static void preorder(Node root){
            if(root==null){
                return;
            }
            System.out.print(root.val+" ");
            preorder(root.left);
            preorder(root.right);
        }

        //to convert normal BST to a balanced BST
        //so first inorder seq ko sorted array bnao
        //then again array se balanced bst

        //inorder traversal ke dauran arraylist fill krna
        public static void getInorder(Node root, ArrayList<Integer> inorder){
            if(root==null){
                return;
            }
            getInorder(root.left, inorder);
            inorder.add(root.val);
            getInorder(root.right, inorder);

        }

        public static Node balanceddBST(ArrayList<Integer> inorder, int start, int end){
            if(start>end){
                return null;
            }
            int mid=(start+end)/2;
            Node rooot=new Node(inorder.get(mid));
            rooot.left=balanceddBST(inorder, start, mid-1);
            rooot.right=balanceddBST(inorder, mid+1, end);
            return rooot;
        }

        //fxtn to combine the operations
        public static Node balBST(Node root){
            //inorder seq
            ArrayList<Integer> inorder= new ArrayList<>();
            getInorder(root, inorder);

            //seq-->balance 
            root=balanceddBST(inorder, 0, inorder.size()-1);
            return root;

        }
    public static void main(String[] args) {
        // int num[]={5,1,3,4,2,7};
        // Node root=null;
        // for(int i=0; i<num.length;i++){
        //     root=build(root, num[i]);
        // }
        // inorder(root);
        // System.out.println();
        //System.out.println(search(root, 4));
        //System.out.println(search(root, 9));

        //printInRange(root, 3, 5);
        // if(isValid(root, null, null)){
        //     System.out.println("valid bst");
        // }else{
        //     System.out.println("invalid bst");
        // }
        // root=mirror(root);
        // inorder(root);

        // int[] arr={3,5,6,8,10,11,12};
        // Node rooot= balancedBST(arr, 0, arr.length-1);
        // preorder(rooot);
        
        Node root= new Node(8);
        root.left= new Node(6);
        root.left.left= new Node(5);
        root.left.left.left= new Node(3);
        root.right= new Node(10);
        root.right.right= new Node(11);
         root.right.right.right= new Node(12);

         preorder(root);

         root=balBST(root);

         preorder(root);

    }
}
