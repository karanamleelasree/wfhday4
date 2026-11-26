import java.util.*;
class College{
public static void main(String[]args){
HashSet<Integer>e1=new HashSet<>();
HashSet<Integer>e2=new HashSet<>();
e1.add(101);
e1.add(102);
e1.add(103);
e1.add(104);
e1.add(102);
System.out.println("Event 1 Registrations:"+e1);
e1.remove(104);
System.out.println("After Cancellation:"+e1);
System.out.println("Student 101 Registered:"+e1.contains(101));
System.out.println("Total Registrations:"+e1.size());
e2.add(102);
e2.add(103);
e2.add(105);
e2.add(106);
System.out.println("Event 2 Registrations:"+e2);
HashSet<Integer>both=new HashSet<>(e1);
both.retainAll(e2);
System.out.println("Students Registered for Both Events:"+both);
HashSet<Integer>all=new HashSet<>(e1);
all.addAll(e2);
System.out.println("All Unique Registrations:"+all);
}
}