import java.util.*;
class  node{
int data;
node next;

node(int data){
this.data=data;
this.next=null;
}
}
public class singlylinkedlistinsert{
node head=null;
public void add(int data){
node newnode=new node(data);
if(head==null){
head=newnode;
}
else{
node current=head;
while(current.next !=null){
current=current.next;
}
current.next=newnode;
}
}
public void display(){
node current=head;
System.out.println("linked list");
while(current !=null){
System.out.print(current.data+"->");
current=current.next;
}
System.out.println("null");
}

public void insertatfirst(int data){
node newnode=new node(data);
if(head==null){
head=newnode;
}
else{
node current=head;
head=newnode;
head.next=current;
}
}

public static void main(String[]args){
singlylinkedlistinsert list=new singlylinkedlistinsert();
Scanner sc=new Scanner(System.in);
System.out.println("enther no of nodes");
int n=sc.nextInt();
for(int i=1;i<=n;i++){
list.add(i*10);
}

list.display();

list.insertatfirst(5);
list.display();
} 
}




             