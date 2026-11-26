import java.util.*;
class CustomerService{
public static void main(String[]args){
LinkedList<String>q=new LinkedList<>();
q.addLast("Rahul");
q.addLast("Priya");
q.addLast("Vijay");
q.addFirst("Emergency");
System.out.println("Waiting Customers:"+q);
System.out.println("Next Customer:"+q.peek());
System.out.println("Served Customer:"+q.poll());
q.remove("Vijay");
System.out.println("Waiting Customers:"+q);
System.out.println("Total Customers:"+q.size());
while(!q.isEmpty()){
System.out.println("Served:"+q.poll());
}
System.out.println("Queue Empty:"+q.isEmpty());
}
}