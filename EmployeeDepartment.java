import java.util.*;
class EmployeeDepartment{
public static void main(String[]args){
TreeMap<Integer,String>e=new TreeMap<>();
e.put(101,"CSE");
e.put(105,"ECE");
e.put(103,"IT");
e.put(104,"EEE");
e.put(102,"MECH");
System.out.println("Employees:"+e);
e.put(103,"AIML");
System.out.println("Updated Department:"+e);
int id=102;
System.out.println("Search Employee:"+e.get(id));
System.out.println("Employee Exists:"+e.containsKey(id));
e.remove(105);
System.out.println("Ascending Order:"+e);
System.out.println("Descending Order:"+e.descendingMap());
System.out.println("First ID:"+e.firstKey());
System.out.println("Last ID:"+e.lastKey());
System.out.println("ID Range:"+e.subMap(102,105));
}
}