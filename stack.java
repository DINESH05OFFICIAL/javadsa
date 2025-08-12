import java.util.*;
class node{
int data;
node next;
public node(int data){
this.data=data;
this.next=null;
}
}
public class stack{
node top;


public void push(int data){
node newnode=new node(data);
newnode.next=top;
top=newnode;
}

public void pop(){
if(top==null){
System.out.println("isempty");
}
else{
top=top.next;
}
}
public void peek(){
yes
}
public void display(){

node current=top;
while(current!=null){
System.out.println(current.data);
current=current.next;
}

}

public static void main(String[]args){
stack st=new stack();
Scanner sc=new Scanner(System.in);
System.out.println("enter the no of stack");
int stack=sc.nextInt();
System.out.println("enter the value");
for(int i=1;i<=stack;i++){
int val=sc.nextInt();
st.push(val);
}
System.out.println("after pop operation");
st.pop();
st.display();
}
}



 