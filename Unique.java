import java.util.HashSet;
class Unique{
    public static void main(String args[]){
        HashSet<String> product = new HashSet<>();
        product.add("bottles");
        product.add("Shoes");
        product.add("Mobiles");
        product.add("Laptop");
        //new products
        product.add("prestige");
        product.add("Tesla");
        product.add("Shoes");
        product.remove("Mobiles");
        String search = "Laptop";
        if(search.contains("Laptop")){
            System.out.println("Product exists");
        }
        else
            System.out.println("Product not exists");
        System.out.println("Displaying all unique products:"+product);
        System.out.println("Total number unique products:"+product.size());
    }
}