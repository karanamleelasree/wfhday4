import java.util.LinkedHashMap;

class Order{
    public static void main(String args[]){
        LinkedHashMap<Integer,String> c = new LinkedHashMap<>();
        //adding new orders
        c.put(1,"Rahul");
        c.put(5,"Priya");
        c.put(4,"Viyay");
        c.put(2,"Geetha");
        c.put(3,"Arjun");
        System.out.println("All orders:"+c);
        c.remove(1,"Rahul");
        System.out.println("Order exists:"+c.containsKey(2));
        System.out.println("received orders:"+c); 
    }
}