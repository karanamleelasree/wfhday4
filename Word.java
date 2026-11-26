import java.util.*;
class Word{
public static void main(String[]args){
HashMap<String,Integer>w=new HashMap<>();
Scanner sc=new Scanner(System.in);
System.out.println("Enter a paragraph:");
String p=sc.nextLine().toLowerCase().replaceAll("[^a-z\\s]","");
String[]words=p.split("\\s+");
for(String word:words){
w.put(word,w.getOrDefault(word,0)+1);
}
for(String word:w.keySet()){
System.out.println(word+" : "+w.get(word));
}
String max="";
int count=0;
for(String word:w.keySet()){
if(w.get(word)>count){
count=w.get(word);
max=word;
}
}
System.out.println("Most Frequent Word:"+max+" : "+count);
System.out.println("Unique Words:"+w.size());
}
}