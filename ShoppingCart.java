import java.util.ArrayList;
class ShoppingCart{
    public static void main(String args[]){
        ArrayList <String> product= new ArrayList<>();
        ArrayList <Integer> quantity = new ArrayList<>();
        product.add("Mobile");
        quantity.add(2);
        product.add("Laptops");
        quantity.add(1);
        product.add("Shoes");
        quantity.add(3);
        product.add("Bottles");
        quantity.add(5);
        product.remove("Shoes");
        System.out.println("Displaying all products:"+product);
        System.out.println("Product exists:"+product.contains("Laptop"));        int total = 0;
        for(int q : quantity)
            total+=q;
        System.out.println("Total products:"+total);
        product.clear();
        quantity.clear();
        System.out.println("After clearing the cart:"+product);

    }
}