import java.util.*;
class Phone{
public static void main(String[]args){
HashMap<String,String>contacts=new HashMap<>();
contacts.put("Rahul","9876543210");
contacts.put("Priya","9123456780");
contacts.put("Anil","9988776655");
contacts.put("Rahul","9000011111");
System.out.println("Search Contact: "+contacts.get("Priya"));
System.out.println("Contact Exists: "+contacts.containsKey("Anil"));
System.out.println("Number Exists: "+contacts.containsValue("9123456780"));
contacts.remove("Anil");
System.out.println("All Contacts: "+contacts);
}
}