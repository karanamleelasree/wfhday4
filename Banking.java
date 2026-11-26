import java.util.HashMap;
class Banking{
public static void main(String[]args){
HashMap<Integer,Double>b=new HashMap<>();
b.put(101,8000.0);
b.put(102,30000.0);
b.put(103,7000.0);
int acc=101;
double deposit=3000.0;
if(b.containsKey(acc)){
b.put(acc,b.get(acc)+deposit);
System.out.println("Deposit Successful");
}
acc=102;
double withdraw=3000.0;
if(b.containsKey(acc)&&b.get(acc)>=withdraw){
b.put(acc,b.get(acc)-withdraw);
System.out.println("Withdraw Successful");
}
acc=103;
if(b.containsKey(acc)){
System.out.println("Balance:"+b.get(acc));
}
System.out.println("All Accounts:"+b);
double total=0;
for(double amount:b.values()){
total+=amount;
}
System.out.println("Total Balance:"+total);
}
}