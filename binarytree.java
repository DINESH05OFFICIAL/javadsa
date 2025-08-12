class node{
char data;
node right;
node left;
public node(char data){
this.data=data;
this.right=this.left=null;
}
}
public class binarytree{
node root;

public binarytree(){
root=null;
}
void inorder(node newnode){
if(newnode!=null){
inorder(newnode.left);
System.out.print(newnode.data+"=>");
inorder(newnode.right);
}
}

void preorder(node newnode){
if(newnode!=null){
preorder(newnode.left);
preorder(newnode.right);
System.out.print(newnode.data+"=>");
}
}

void postorder(node newnode){
if(newnode!=null){
System.out.print(newnode.data+"=>");
postorder(newnode.left);
postorder(newnode.right);
}
}

public static void main(String[] args){
binarytree BT=new binarytree();
BT.root=new node('A');
BT.root.left=new node('B');
BT.root.right=new node('C');
BT.root.left.left=new node('D');
BT.root.left.right=new node('E');
BT.root.right.left=new node('F');
BT.root.right.right=new node('G');

System.out.print("INORDER"+"=>");
BT.inorder(BT.root);
System.out.println();

System.out.print("PREORDER"+"=>");
BT.preorder(BT.root);
System.out.println();

System.out.print("POSTORDER"+"=>");
BT.postorder(BT.root);
System.out.println();
}
}






