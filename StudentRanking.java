import java.util.*;
class StudentRanking{
public static void main(String[]args){
HashMap<String,Integer>s=new HashMap<>();
TreeSet<Integer>m=new TreeSet<>();
s.put("Rahul",85);
s.put("Priya",95);
s.put("Vijay",72);
s.put("Geetha",60);
s.put("Roopa",95);
for(int marks:s.values()){
m.add(marks);
}
System.out.println("Students Marks:"+s);
System.out.println("Unique Marks:"+m);
System.out.println("Highest Marks:"+m.last());
System.out.println("Lowest Marks:"+m.first());
int total=0,pass=0,fail=0,max=0;
for(Map.Entry<String,Integer>e:s.entrySet()){
total+=e.getValue();
if(e.getValue()>80){
System.out.println("Above 80:"+e.getKey()+"="+e.getValue());
}
if(e.getValue()>=40){
pass++;
}else{
fail++;
}
if(e.getValue()>max){
max=e.getValue();
}
}
System.out.println("Class Average:"+(total/s.size()));
System.out.println("Top Students:");
for(Map.Entry<String,Integer>e:s.entrySet()){
if(e.getValue()==max){
System.out.println(e.getKey()+"="+e.getValue());
}
}
System.out.println("Passed:"+pass);
System.out.println("Failed:"+fail);
}
}