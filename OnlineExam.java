import java.util.TreeMap;
class OnlineExam{
public static void main(String args[]){
TreeMap<String,Integer>s=new TreeMap<>();
s.put("Rahul",85);
s.put("Priya",95);
s.put("Roopa",78);
s.put("Vijay",90);
s.put("Geetha",88);
System.out.println(s);
s.put("Roopa",92);
s.remove("Geetha");
System.out.println("FirstKey:"+s.firstKey());
System.out.println("LastKey:"+s.lastKey());
System.out.println("Ascending Order:"+s);
System.out.println("Descending Order:"+s.descendingMap());
System.out.println("Reverse Order:");
for(String i:s.descendingKeySet()){
System.out.println(i+"="+s.get(i));
}
}
}