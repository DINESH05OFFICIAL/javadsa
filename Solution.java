   class TreeNode {
      int val;
      TreeNode left;
      TreeNode right;
   
   public TreeNode(int val) {
 this.val = val; 
 this.left=this.right=null;
}
       }
 public class Solution {
TreeNode root;
public Solution(){
root=null;
}
void inorder(TreeNode node){
        if(node!=null){
             inorder(node.left);
             System.out.println(node.val);
             inorder(node.right);
        }
    }
public static void main(String[]args){
Solution SS=new Solution();
SS.root=new TreeNode(1);
SS.root.left=new TreeNode(2);
SS.root.right=new TreeNode(3);
SS.root.left.left=new TreeNode(4);
SS.root.left.right=new TreeNode(5);
SS.root.right.right=new TreeNode(8);
SS.root.right.left=new TreeNode(9); 

System.out.println("Inorder");
SS.inorder(SS.root);

   }
    
}