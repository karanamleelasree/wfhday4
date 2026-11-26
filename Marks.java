import java.util.HashMap;
class Marks{
    public static void main(String args[]){
        HashMap<String,Integer> s = new HashMap<>();
        s.put("Rahul",100);
        s.put("Anjali",95);
        s.put("Sanjay",90);
        s.put("Nidhi",80);
        s.put("Rahul",105);
        System.out.println("Marks exists:"+s.containsKey("Rahul"));
        s.remove("Nidhi",80);
        System.out.println(s);
        System.out.println("Student:"+s.get("Sanjay"));
        int sum=0;
        for(int m :s.values())
            sum += m;
        double average =(double) sum /s.size();
        System.out.println("Average:"+average);   }
}