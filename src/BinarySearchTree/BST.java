package BinarySearchTree;

import java.util.ArrayList;
import java.util.List;

public class BST {
    TreeNode root;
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

    public TreeNode insert(int data)
    {
        root = insert(root,data);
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

    public TreeNode delete(TreeNode root, int key)
    {
        if(root == null) return null;

        if(key < root.data)
            root.left = delete(root.left, key);
        else if (key > root.data)
            root.right = delete(root.right, key);
        else{
            if(root.left == null && root.right == null)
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

    public TreeNode delete(int key)
    {
        return delete(root, key);
    }

    public List<Integer> preorder(TreeNode root)
    {
        List<Integer> list = new ArrayList<>();
        if(root == null) return list;

        list.addAll(preorder(root.left));
        list.add(root.data);
        list.addAll(preorder(root.right));
        return list;
    }
    public List<Integer> preorder()
    {
        return preorder(root);
    }

    public List<Integer> inorder(TreeNode root)
    {
        List<Integer> list = new ArrayList<>();
        if(root == null) return list;

        list.addAll(inorder(root.left));
        list.add(root.data);
        list.addAll(inorder(root.right));
        return list;
    }

    public List<Integer> inorder()
    {
        return inorder(root);
    }

    public List<Integer> postorder(TreeNode root)
    {
        List<Integer> list = new ArrayList<>();
        if(root == null) return list;

        list.addAll(postorder(root.left));
        list.add(root.data);
        list.addAll(postorder(root.right));
        return list;
    }

    public List<Integer> postorder()
    {
        return postorder(root);
    }

    public int closest(int key)
    {
        return closest(root, key);
    }

    public int closest(TreeNode root, int key)
    {
        int closestKey = root.data;

        while(root != null)
        {
            if(Math.abs(root.data - key) < Math.abs(closestKey - key) || (Math.abs(root.data - key) == Math.abs(closestKey - key)
            && root.data < closestKey))
                closestKey = root.data;
            if(root.data == key)
                return root.data;
            root = (key < root.data) ? root.left : root.right;
        }
        return closestKey;
    }
    public int kthLargetElement(int k)
    {
        List<Integer> list = inorder();

       return list.get(list.size() - k);
    }

    public static void main(String[] args) {
        BST tree = new BST();
        tree.insert(10);
        tree.insert(5);
        tree.insert(12);
        tree.insert(9);
        tree.insert(20);
        tree.insert(15);
        tree.insert(1);


        int k = 1;
        int num = tree.kthLargetElement(k);
        System.out.println(num);
        List<Integer> inorder = tree.inorder();
        for(int n: inorder)
            System.out.print(n+" ");

        tree.delete(15);
        System.out.println();

        List<Integer> list = tree.inorder();
        for(int n: list)
            System.out.print(n+" ");

        System.out.println();
        System.out.println(tree.closest(11));

    }
}
