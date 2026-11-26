import java.util.HashMap;
import java.util.Map;
class ProductInventory{
public static void main(String[]args){
HashMap<Integer,Integer>products=new HashMap<>();
products.put(101,10);
products.put(102,3);
products.put(103,8);
products.put(104,0);
products.put(101,15);
products.put(103,products.get(103)-2);
int id=102;
System.out.println("Product "+id+" Quantity: "+products.get(id));
System.out.println("Low Stock Products:");
for(Map.Entry<Integer,Integer>e:products.entrySet()){
if(e.getValue()<5){
System.out.println(e.getKey()+" : "+e.getValue());
}
}
products.remove(104);
System.out.println("All Products: "+products);
}
}