package BinarySearchTrees;

import java.util.*;

public class largestBSTinBT {
    static class Node{
        int val;
        Node left;
        Node right;

        Node(int val){
            this.val=val;
        }
    }

    static class Info{//not public class()
        boolean isBST;
        int size;
        int min;
        int max;
        public Info(boolean isBST, int size, int min, int max){
            this.isBST=isBST;
            this.size=size;
            this.min=min;
            this.max=max;

        }
    }

    public static int maxSize=0;

    public static Info largestBST(Node root){
        if(root==null){
            return new Info(true, 0, Integer.MAX_VALUE, Integer.MIN_VALUE);
        }
        Info leftinfo=largestBST(root.left);
        Info rightinfo= largestBST(root.right);
        int size=leftinfo.size+rightinfo.size+1;
        int min= Math.min(root.val,Math.min(leftinfo.min,rightinfo.min));
        int max= Math.max(root.val,Math.max(leftinfo.max,rightinfo.max));

        if(root.val<leftinfo.max || root.val>rightinfo.min){
            return new Info(false, size, min, max);
        }

        if(leftinfo.isBST && rightinfo.isBST){
            maxSize=Math.max(size,maxSize );
            return new Info(true, size, min, max);
        }

        return new Info(false, size, min, max);
    }
    public static void main(String[] args) {
        Node root = new Node(50);
        root.left = new Node(30);
        root.left.left = new Node(5);
        root.left.right = new Node(20);

        root.right = new Node(60);
        root.right.left = new Node(45);
        root.right.right = new Node(70);
        root.right.right.left = new Node(65);
        root.right.right.right = new Node(80);

        Info a= largestBST(root);
        System.out.println(maxSize+"max size of bst");
    }
}
