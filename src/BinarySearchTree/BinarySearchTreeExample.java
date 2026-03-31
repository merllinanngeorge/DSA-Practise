package BinarySearchTree;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class BinarySearchTreeExample {
    TreeNode root;

    public TreeNode insert(int data)
    {
        root = insert(root, data);
        return root;
    }

    public TreeNode insert(TreeNode root, int data)
    {
        if(root == null)
            return new TreeNode(data);
        if(data < root.data)
            root.left = insert(root.left, data);
        else
            root.right = insert(root.right, data);
        return root;
    }

    public TreeNode delete(int key)
    {
        root = delete(root, key);
        return root;
    }

    public TreeNode delete(TreeNode root, int key)
    {
        if(root == null) return root;
        if(key < root.data)
            root.left = delete(root.left,key);
        else if(key > root.data)
            root.right = delete(root.right, key);
        else{
            if(root.left == null && root.right==null)
                return null;
            if(root.left == null)
                return root.right;
            if(root.right == null)
                return root.left;

            TreeNode successor = findMin(root.right);
            root.data = successor.data;
            root.right = delete(root.right, successor.data);
        }
        return root;
    }

    public TreeNode findMin(TreeNode node)
    {
        while(node.left != null)
        {
            node = node.left;
        }
        return node;
    }

    public List<Integer> inorder()
    {
        List<Integer> list = new ArrayList<>();
        inorder(root,list);
        return list;
    }

    public void inorder(TreeNode root, List<Integer> list)
    {
        if(root == null)
            return;
        inorder(root.left,list);
        list.add(root.data);
        inorder(root.right,list);
    }

    public List<Integer> preorder()
    {
        List<Integer> list = new ArrayList<>();
        preorder(root, list);
        return list;
    }

    public void preorder(TreeNode root, List<Integer> list)
    {
        if(root == null)
            return;
        list.add(root.data);
        preorder(root.left, list);
        preorder(root.right, list);
    }

    public List<Integer> postorder()
    {
        List<Integer> list = new ArrayList<>();
        postorder(root, list);
        return list;
    }

    public void postorder(TreeNode root, List<Integer> list)
    {
        if(root == null)
            return;
        postorder(root.left, list);
        postorder(root.right, list);
        list.add(root.data);
    }

    public int closest(int key)
    {
        return closest(root, key);
    }

    public int closest(TreeNode root, int key)
    {
        if (root == null) {
            throw new IllegalArgumentException("Tree is empty");
        }

        int closestData = root.data;

        while (root != null)
        {
            if (Math.abs(root.data - key) < Math.abs(closestData - key) ||
                    (Math.abs(root.data - key) == Math.abs(closestData - key) && root.data < closestData)) {
                closestData = root.data;
            }

            if (root.data == key)
                return root.data;

            root = (key < root.data) ? root.left : root.right;
        }
        return closestData;
    }


    public static void main(String[] args) {
        BinarySearchTreeExample bst = new BinarySearchTreeExample();

        bst.insert(20);
        bst.insert(10);
        bst.insert(70);
        bst.insert(30);
        bst.insert(90);
        bst.insert(40);
        bst.insert(50);
        bst.insert(60);

        List<Integer> inorderList = bst.inorder();

        for(int num: inorderList)
            System.out.print(num+" ");

        bst.delete(50);
        System.out.println();
        List<Integer> list = bst.inorder();

        for(int num: list)
            System.out.print(num+" ");
        System.out.println();
        System.out.println(bst.closest(40));

    }
}
