import java.util.*;
class node{
int data;
node next;

node(int data){
this.data=data;
this.next=null;
}
}
public class singlylinkedlistinsertion{
node head=null;
public void add(int data){
node newnode=new node(data);
if(head==null){
head=newnode;
}
else{
node current=head;
while(current.next!=null){
current=current.next;
}
current.next=newnode;
}
}
public void display(){
node current=head;
while(current !=null){
System.out.print(current.data+">");
current=current.next;
}
System.out.print("null");
}
public void insertion(int data,int position){

node newnode=new node(data);

if(position==1){
newnode.next=head;
head=newnode;
return;

}
node current=head;
int count=1;
while(current!=null && count<position-1){
 current=current.next;
count++;
}
newnode.next=current.next;
current.next=newnode;
}
public static void main(String[]args){

singlylinkedlistinsertion list=new singlylinkedlistinsertion();

Scanner sc=new Scanner(System.in);
System.out.println("Enter The no of nodes");
int n=sc.nextInt(); 
for(int i=1;i<=n;i++){
list.add(i*2);
}
System.out.println("linkedlist");

list.display();

list.insertion(33,2);
System.out.println("insertion linked list");
list.display();
}
}







 




