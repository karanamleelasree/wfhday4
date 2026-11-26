import java.util.ArrayList;
class StudentName{
    public static void main(String args[]){
        ArrayList<String> s = new ArrayList<>();
        s.add("Arun");
        s.add("Arjun");
        s.add("Ajay");
        s.add("jai");
        s.add("vijay");
        s.add("sanjeev");
        s.add("Anjali");
        s.add("Poojitha");
        s.add("Pallavi");
        s.add("Roopa");
        System.out.println(s);
        s.remove("sanjeev");
        s.set(0,"Pooja");
        System.out.println("Student exists:"+s.contains("jai"));
        System.out.println("Total no.of students:"+s.size());
        System.out.println("After Removal:"+s);
    }
}