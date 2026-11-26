import java.util.ArrayList;
import java.util.Collections;
class EmployeeAttendance{
    public static void main(String args[]){
        ArrayList<String> name = new ArrayList<>();
        name.add("Arun");
        name.add("Arjun");
        name.add("Ajay");
        name.add("Vijay");
        //newly present names
        name.add("Charan");
        name.add("Anjali");
        name.remove("Arun");
        System.out.println("Displaying attended members:"+name);
        System.out.println("Member exists:"+name.contains("Arjun"));
        System.out.println("Total no of present employees:"+name.size());
        Collections.reverse(name);
        System.out.println("Reversed List:"+name);
    }
}