import java.util.HashSet;
class Student{
    public static void main(String args[]){
        HashSet<Integer> id = new HashSet<>();
        id.add(1);
        id.add(3);
        id.add(7);
        id.add(4);
        id.add(9);
        //adding new student id
        id.add(5);
        id.add(2);
        id.remove(3);
        System.out.println("id exists:"+id.contains(7));
        System.out.println("All registered student ids:"+id);
        System.out.println("Total no. of  ids:"+id.size()); 
    }
}