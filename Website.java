import java.util.LinkedHashSet;
class Website{
    public static void main(String args[]){
        LinkedHashSet<Integer> id= new LinkedHashSet<>();
        id.add(1);
        id.add(3);
        id.add(7);
        id.add(4);
        id.add(9);
        //adding new student id
        id.add(5);
        id.add(2);
        id.remove(3);
        
        System.out.println("All visitors ids:"+id);
        System.out.println("already exists:"+id.contains(2));
        System.out.println("Total no of visitors:"+id.size());
    }
}