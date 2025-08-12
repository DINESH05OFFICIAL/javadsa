import java.util.*;
class node{
int data;
node next;

public node(int data){
this.data=data;
this.next=null;
}
}
public class queue{
node front=null;
node rear=null;ts
public void enqueue(int data){

node newnode=new node(data);
if(front ==null){
front=rear=newnode;
}
rear.next=newnode;
rear=newnode;
}
public void dequeue(){
if(front==null){
System.out.println("isempty");
}
node current=front;
front=front.next;
current=null;
}
public void display(){
node current=front;
while(current!=null){
System.out.print(current.data+">");
current=current.next;
}

}

public static void main(String[]args){
queue Qe=new queue();
Scanner scan=new Scanner(System.in);
System.out.println("enter the no of length");
int len=scan.nextInt();
System.out.print("enter the value");
for(int i=0;i<len;i++){
int val=scan.nextInt();

Qe.enqueue(val);
}
System.out.println("after dequeue");
Qe.dequeue();
Qe.display();
}}

