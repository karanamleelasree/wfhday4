import java.util.Collections;
import java.util.HashMap;
class Salary {
    public static void main(String[] args) {
        HashMap<Integer,Double> s = new HashMap<>();
        s.put(101,25000.0);
        s.put(102,30000.0);
        s.put(103,100000.0);
        s.put(589,200000.0);
        System.out.println(s);
        s.put(103,50000.0);
        System.out.println("Employee id exists:"+s.containsKey(102));
        System.out.println("all ids and salaries:"+s.entrySet());
        double max = Collections.max(s.values());
        System.out.println("Highest salary:"+max);
        for(int id :s.keySet()){
            if(s.get(id)==max){
                System.out.println("Employee:"+id);
            }
        }
    }
}
