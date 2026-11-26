
import java.util.Collections;
import java.util.ArrayList;
class Library{
    public static void main(String args[]){
        ArrayList<String> l = new ArrayList<>();
        l.add("Beliver");
        l.add("Perfect");
        l.add("Faded");
        l.add("Closer");
        l.add("calm down");
        System.out.println("Book titles:"+l);
        l.remove("calm down");
        l.set(2,"Ramayanam");
        System.out.println("All available books:"+l);
        System.out.println("Total no of books:"+l.size());
        Collections.reverse(l);
        System.out.println("Reverse order of books:"+l);

    }
}