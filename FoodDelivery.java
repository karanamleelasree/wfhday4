import java.util.LinkedHashMap;
import java.util.Scanner;

class FoodDelivery{
    public static void main(String[] args) {
        LinkedHashMap<Integer,String> l = new LinkedHashMap<>();
        l.put(101,"Packing");
        l.put(102,"Preparing");
        l.put(103,"Packed");
        l.put(104,"Out for delivery");
        l.put(105,"Delivered");
        System.out.println("Food Delivery tracking:");
        l.put(103,"Delivered");
        Scanner sc = new Scanner(System.in);
        int id = sc.nextInt();
        if(l.containsKey(id)){
            System.out.println("Order Status:"+l.get(id));
        }
        else{
            System.out.println("Order ID not found.");
        }
        sc.close();

    }
}