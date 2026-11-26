import java.util.TreeSet;
class Sorted{
    public static void main(String args[]){
        TreeSet<Integer> id = new TreeSet<>();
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
        System.out.println("All registered Employee ids:"+id);
        int max = id.last();
        int min = id.first();
        System.out.println("Maximum :"+max);
        System.out.println("Minimum :"+min);
        for(int i : id){
            if(i >= min && i <= max){
                System.out.println(i);
            }
        }
        int ids =2;
        System.out.println("Next higher ID:"+id.higher(ids));
        System.out.println("Next Lower ID:"+id.lower(ids));

    }
}