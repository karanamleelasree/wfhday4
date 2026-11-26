import java.util.LinkedHashMap;
class DailySales{
public static void main(String[]args){
LinkedHashMap<String,Integer>d=new LinkedHashMap<>();
d.put("Rahul",2);
d.put("Priya",4);
d.put("Vijay",7);
d.put("Geetha",5);
d.put("Roopa",3);
System.out.println("Daily sales:"+d);
d.put("Rahul",8);
System.out.println("Daily sales:"+d);
int total=0;
for(int quantity:d.values()){
total+=quantity;
}
System.out.println("Total quantity:"+total);
int max=0;
String name="";
for(String key:d.keySet()){
if(d.get(key)>max){
max=d.get(key);
name=key;
}
}
System.out.println("Highest Sales:"+name+"="+max);
}
}