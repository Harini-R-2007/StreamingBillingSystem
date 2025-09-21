import java.util.Scanner;
class subscriber{
 private int subscriberid;
 private String name;
 private boolean previousmonthstatus;
 private boolean currentmonthstatus;
 private String subscriptiontype;
 public subscriber(int subscriberid,String name,boolean previousmonthstatus ,boolean currentmonthstatus,String subscriptiontype){
  this.subscriberid=subscriberid;
  this.name=name;
  this.previousmonthstatus=previousmonthstatus;
  this.currentmonthstatus=currentmonthstatus;
  this.subscriptiontype=subscriptiontype.toLowerCase();
  }
 public int calculatebill(){
  if(!currentmonthstatus){
   return 0;
   }
   switch(subscriptiontype){
    case"basic":
     return 199;
    case"Standard":
     return 499;
    case"premium":
     return 799;
    default:
     System.out.println("Invalid Subscription type!");
      return 0;
     }
     }
  public void displaybill(){
   System.out.println("\n--Subscription Bill---");
   System.out.println("SubscriptionID:"+subscriberid);
   System.out.println("Subscribername:"+name);
   System.out.println("PreviousMonth Subsription:"+(previousmonthstatus?"Active":"Inactive"));
   System.out.println("currentmonth subscription:"+(currentmonthstatus?"Active":"INactive"));
   System.out.println("Subscription Type:"+subscriptiontype);
   System.out.println("TotalBill Amount+:Rs:"+calculatebill());
   }
  }
 public class StreamingBillingSystem{
  public static void main(String[]args){
   Scanner scanner=new Scanner(System.in);
   System.out.print("Enter SubscriberID:");
   int id=scanner.nextInt();
   System.out.print("Enter Subscribername:");
   String name=scanner.nextLine();
   System.out.print("Was Subscription active last month/?(true/False):");
   boolean previousmonthstatus=scanner.nextBoolean();
   System.out.print("Is Subscription active this month?(true/false):");
   boolean currentmonthstatus=scanner.nextBoolean();
   scanner.nextLine();
   System.out.print("Enter SubscriptionType/Basic/Standars?Premium):");
   String type=scanner.nextLine();
   subscriber S1=new subscriber(id,name,previousmonthstatus,currentmonthstatus,type);
   S1.displaybill();
   scanner.close();
   }
  }
  
  
