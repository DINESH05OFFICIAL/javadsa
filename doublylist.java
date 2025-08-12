class node{
int data;
node next;
node prev;
public node(int data){
this.data=data;
this.next=null;
this.prev=null;
}
}
public class doublylist{
public static void main(String[]args){

node head=new node(0);
node x1=new node(1);
node x2=new node(2);
node x3=new node(3);

 head.next=x1;
head.prev=null;
x1.next=x2;
x1.prev=head;

x2.next=x3;
x2.prev=x1;

x3.prev=x2;
x3.next=null;
node current=head;
 while (current!=null){
current=current.next;
}
for(node i=current;i!=null;i=i.prev){
System.out.print(i.data+"->");
}
System.out.print("null");

}
}





