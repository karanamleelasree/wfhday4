import java.util.TreeSet;
class Course {
    public static void main(String args[]){
        TreeSet<String> t = new TreeSet<>();
        t.add("Java");
        t.add("Python");
        t.add("React");
        t.add("SQL");
        t.add("MongoDB");
        System.out.println("Skills:"+t);
        t.remove("Python");
        System.out.println("Skill exists:"+t.contains("MongoDB"));
        System.out.println("First skill:"+t.first());
        System.out.println("Last Skill:"+t.last());
        System.out.println("Skills in Descending order:"+t.descendingSet());
    }
    
}
