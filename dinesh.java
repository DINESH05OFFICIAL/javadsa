class Node{
int data;
Node right;
Node left;
public Node(int data){
this.data=data;
Node.right=Node.left=null;
}
}
public class dinesh{
node root;
public void Tree(Node root){
Node root=null;
}
void insert(int data){
//Node newnode=new Node(data);
if(root==null){
root.data=data;
}
else{
if(root.data>data){
insert(root.left.data);
}
else
{
insert(root.right.data);
}
}
}
void inorder(Node root){
if(root!=null){

inorder(root.left);
System.out.print(root.data+"");
inorder(root.right);
}
}

public static void main(String[]  args){
dinesh binarysearchtree=new dinesh();
binarysearchtree.insert(10);
binarysearchtree.insert(20);
binarysearchtree.insert(30);
binarysearchtree.insert(50);
binarysearchtree.insert(40);
System.out.println("inorder");
binarysearchtree.inorder(root);
}

}










