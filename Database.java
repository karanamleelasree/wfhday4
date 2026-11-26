import java.util.TreeMap;
class Database{
    public static void main(String args[]){
        TreeMap<Integer,String> s = new TreeMap<>();
        s.put(101,"Rahul");
        s.put(105,"Priya");
        s.put(103,"Roopa");
        s.put(104,"Vijay");
        s.put(102,"Geetha");
        System.out.println(s);
        s.put(103,"trisha");
        s.remove(102);
        System.out.println("Firstkey:"+s.firstKey());
        System.out.println("LastKey:"+s.lastKey());
        System.out.println("Ascending order:"+s);
        System.out.println("Descending order:"+s.descendingMap());
        int max = 105;
        int min = 101;
        for( int i : s.keySet()){
            if(i > min && i < max){
                System.out.println(i);
            }
        }

    }
}