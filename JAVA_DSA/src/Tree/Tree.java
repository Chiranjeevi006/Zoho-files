package Tree;

public class Tree {
    class TreeNode{
        TreeNode left;
        TreeNode right;
        int data;
        TreeNode(int data){
            this.data=data;
            left=null;
            right=null;
        }
    }
    TreeNode root=null;
    Tree(int data){
        root=insertRec(root,data);
    }
    public TreeNode insertRec(TreeNode root,int data){
        if(root==null){
            return new TreeNode(data);
        }
        if(root.data>data){
            root.left=insertRec(root.left,data);
        }
        else if(root.data<data){
            root.right=insertRec(root.right,data);
        }
        return root;
    }

}
