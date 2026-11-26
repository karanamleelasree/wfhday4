import java.util.ArrayList;
import java.util.Collections;
class Price{
    public static void main(String args[]){
        ArrayList<Integer> price = new ArrayList<>();
        price.add(10);
        price.add(20);
        price.add(30);
        price.add(40);
        price.add(50);
        price.add(60);
        price.add(70);
        price.add(80);
        price.add(90);
        price.add(100);
        System.out.println("Displaying all prices:"+price);
        price.set(0,0);
        int max = Collections.max(price);
        int min = Collections.min(price);
        System.out.println("Maximum price:"+max);
        System.out.println("Minimum price :"+min);
                int sum =0;
        for(int p : price)
            sum+=p;
        double average = (double) sum /price.size();
        Collections.sort(price);
        System.out.println("Ascending order :"+price);
        for(int p : price){
            if(p>=min && p<= max){
                System.out.println(p);
            }
        }
    }
}