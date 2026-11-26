import java.util.LinkedList;
class Music{
    public static void main(String args[]){
        LinkedList<String> play = new LinkedList<>();
        play.add("Perfect");
        play.add("Beliver");
        play.add("Diamonds");
        play.add("Faded");
        play.add("Calm Down");
        play.addFirst("Closer");
        play.addLast("Memories");
        System.out.println("Current playList:"+play);
        play.removeFirst();
        play.removeLast();
        System.out.println("After Removal:"+play);
        play.getFirst();
        System.out.println("First song:"+play.getFirst());
        play.getLast();
        System.out.println("Last song:"+play.getLast());
        System.out.println("Song exists :"+play.contains("Faded"));
        play.remove(0);
        System.out.println("Updated list:"+play);
    }
}