import java.util.LinkedHashSet;
class Contact{
    public static void main(String args[]){
        LinkedHashSet<String> name = new LinkedHashSet<>();
        name.add("Arun");
        name.add("Arjun");
        name.add("Anjali");
        name.add("Meera");
        name.add("Nidhi");
        name.remove("Meera");
        System.out.println("Contact exists:"+name.contains("Nidhi"));
        System.out.println("Displaying all contacts:"+name);    
    }
}