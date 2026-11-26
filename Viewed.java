import java.util.LinkedHashSet;

class Viewed{
    public static void main(String[] args) {
        LinkedHashSet<String> p = new LinkedHashSet<>();
        p.add("Mobiles");
        p.add("Laptops");
        p.add("Bottles");
        p.add("Watches");
        System.out.println("Recently Viewed:"+p);
        System.out.println("Product exists:"+p.contains("Laptops"));
        p.remove("Bottles");
        System.out.println("Total no of unique viewed products:"+p.size());

    }
}