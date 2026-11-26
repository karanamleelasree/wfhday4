import java.util.LinkedList;
class History {
    public static void main(String[] args) {
        LinkedList<String> url = new LinkedList<>();
        url.add("https://google.com");
        url.add("https://Amazon.com");
        url.add("https://eduskills.com");
        url.add("https://nptel.com");
        //Adding newly visited websites
        url.add("https://Leetcodelogin.com");
        url.add("https://HackerRank.com");
        System.out.println("Displaying browsing history:"+url);
        url.removeFirst();
        url.removeLast();
        url.getFirst();
        System.out.println("Fisrt url:"+url.getFirst());
        url.getLast();
        System.out.println("Last url:"+url.getLast());
        String search = "https://google.com";
        if(url.contains(search))
            System.out.println("Website visited");
        else
            System.out.println("Not visited");
        url.clear();
        System.out.println("History after clearing :"+url);
    }
}
