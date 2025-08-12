
class listnode{
int data;
listnode next;

listnode(int data){
this.data=data;
this.next=null;
}
}
public class listnode1{
public static void main(String[]args){
listnode head=null;
listnode x1=new listnode(10,1);
listnode x2=new listnode(20,2);
listnode x3=new listnode(30,3);

System.out.println(x1.data+"\t"+x1.next);
System.out.println(x2.data+"\t"+x2.next);
System.out.println(x3.data+"\t"+x3.next);
}
}