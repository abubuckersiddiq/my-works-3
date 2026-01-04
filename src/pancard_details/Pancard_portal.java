//package pancard_details;
//import java.util.*;
//public class Pancard_portal {
//	
//	
//	
//	static Scanner sc=new Scanner(System.in);
//	static boolean flag=true;
//	public static void main(String[]args)
//	{
//	Pancard card1=new Pancard("Adlin","123@TN",28,9876543210l);
//	Pancard card2=new Pancard("Reegan","12398",29,9876543210l);
//	Pancard card3=new Pancard("Nisha","JIQ241",25,6374916105L);
//
//	Pancard cards[]={card1,card2,card3};
//
//	do
//	{
//	System.out.println("\t\t\t Welcome to Pan Card Portal");
//	   System.out.println("\t\t\t Initiative of Govt. of India");
//	System.out.println("\t\t\t================================");
//	System.out.println("\t\t\t 1.Get Info\n\t\t\t2.Set Info\n\t\t\t3.Exit");
//	System.out.print("\t\t\tEnter your Choice:");
//	int choice=sc.nextInt();
//	switch (choice)
//	{
//	case 1 :{
//	int user_choice;
//	do
//	{
//	  user_choice=getUsers(cards);
//	  if (user_choice<=cards.length && user_choice!=0)
//	  {
//	         getUserInfo(cards[user_choice-1]);
//	  }
//	}
//	while(user_choice!=0);
//	break;
//	}
//	case 2:{
//	int user_choice;
//	do
//	{
//	  user_choice=getUsers(cards);
//	  if (user_choice<=cards.length && user_choice!=0)
//	  {
//	     setUserInfo(cards[user_choice-1]);
//	  }
//	}
//	while(user_choice!=0);
//	break;
//
//	}
//	default :
//	{
//	System.out.println("\t\t\tThank You for using the Portal");
//	flag=false;
//	}
//	}
//	}
//	while (flag);
//
//	}
//	public static int getUsers(Pancard[] cards){
//	for (int  i=0;i<cards.length ;i++ )
//	{
//	System.out.println("\t\t\t"+(i+1)+"."+cards[i].getName());
//	}
//	   System.out.println("\t\t\t"+(cards.length+1)+".Exit");
//	   System.out.print("\t\t\tEnter your choice:");
//	   int choice=sc.nextInt();
//	if (choice==cards.length+1)
//	{
//	System.out.println("\t\t\tThank You");
//	return 0;
//	}
//	return choice;
//	}
//	public static void getUserInfo(Pancard card){
//	boolean flag=true;
//	do
//	{
//	System.out.println("\t\t\t1.Name\n\t\t\t2.Panno\n\t\t\t3.Age\n\t\t\t4.Contact\n\t\t\t5.Exit");
//	   System.out.print("\t\t\tEnter your choice:");
//	   int choice=sc.nextInt();
//	switch (choice)
//	{
//	case 1:
//	{
//	System.out.println("\t\t\t"+card.getName());
//	break;
//	   }
//	case 2:
//	{
//	System.out.println("\t\t\t"+card.getPanno());
//	break;
//	}
//	case 3:
//	{
//	System.out.println("\t\t\t"+card.getAge());
//	    break;
//	}
//	case 4:
//	{
//	System.out.println("\t\t\t"+card.getContact());
//	   break;
//	}
//	default :
//	    {
//	System.out.println("\t\t\tThank You");
//	flag=false;
//	}
//	}
//	}
//	while (flag);
//	}
//
//
//	public static void setUserInfo(Pancard card ){
//	boolean flag=true;
//	do
//	{
//	System.out.println("\t\t\t1.Name\n\t\t\t2.Age\n\t\t\t3.Contact\n\t\t\t4.Exit");
//	   System.out.print("\t\t\tEnter your choice:");
//	   int choice=sc.nextInt();
//	switch (choice)
//	{
//	case 1:
//	{
//	System.out.print("Enter updated name:");
//
//	String user_name=sc.nextLine();
//	   user_name=sc.nextLine();
//	card.setName(user_name);
//	System.out.println("\t\t\t"+card.getName());
//	   }
//	break;
//
//	case 2:
//	{
//	System.out.print("Enter updated age:");
//	int user_age=sc.nextInt();
//	card.setAge(user_age);
//	System.out.println("\t\t\t"+card.getAge());
//	    break;
//	}
//	case 3:
//	{
//	   System.out.print("Enter updated contact:");
//	long user_contact=sc.nextLong();
//	card.setContact(user_contact);
//	System.out.println("\t\t\t"+card.getContact());
//	   break;
//	}
//	default :
//	    {
//	System.out.println("\t\t\tThank You for using the Portal");
//	flag=false;
//	}
//	}
//	}
//	while (flag);
//	}
//	
//
//	}































package pancard_details;
import java.util.*;

public class Pancard_portal {

    static Scanner sc = new Scanner(System.in);
    static boolean flag = true;

    public static void main(String[] args) {
        Pancard card1 = new Pancard("Adlin", "123@TN", 28, 9876543210L);
        Pancard card2 = new Pancard("Reegan", "12398", 29, 9876543210L);
        Pancard card3 = new Pancard("Nisha", "JIQ241", 25, 6374916105L);

        Pancard[] cards = {card1, card2, card3};

        do {
            System.out.println("\n\t\t\tWelcome to PAN Card Portal");
            System.out.println("\t\t\tInitiative of Govt. of India");
            System.out.println("\t\t\t=================================");
            System.out.println("\t\t\t1. Get Info");
            System.out.println("\t\t\t2. Set Info");
            System.out.println("\t\t\t3. Exit");
            System.out.print("\t\t\tEnter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    handleGetInfo(cards);
                    break;
                case 2:
                    handleSetInfo(cards);
                    break;
                case 3:
                    System.out.println("\t\t\tThank you for using the PAN Card Portal.");
                    flag = false;
                    break;
                default:
                    System.out.println("\t\t\tInvalid choice. Please try again.");
            }
        } while (flag);
    }

    public static int getUsers(Pancard[] cards) {
        for (int i = 0; i < cards.length; i++) {
            System.out.println("\t\t\t" + (i + 1) + ". " + cards[i].getName());
        }
        System.out.println("\t\t\t" + (cards.length + 1) + ". Exit");
        System.out.print("\t\t\tEnter your choice: ");
        int choice = sc.nextInt();

        if (choice == cards.length + 1) {
            System.out.println("\t\t\tReturning to main menu.");
            return 0;
        }

        if (choice < 1 || choice > cards.length) {
            System.out.println("\t\t\tInvalid user choice.");
            return 0;
        }

        return choice;
    }

    public static void handleGetInfo(Pancard[] cards) {
        int user_choice;
        do {
            user_choice = getUsers(cards);
            if (user_choice != 0) {
                getUserInfo(cards[user_choice - 1]);
            }
        } while (user_choice != 0);
    }

    public static void handleSetInfo(Pancard[] cards) {
        int user_choice;
        do {
            user_choice = getUsers(cards);
            if (user_choice != 0) {
                setUserInfo(cards[user_choice - 1]);
            }
        } while (user_choice != 0);
    }

    public static void getUserInfo(Pancard card) {
        boolean innerFlag = true;
        do {
            System.out.println("\n\t\t\t1. Name");
            System.out.println("\t\t\t2. PAN Number");
            System.out.println("\t\t\t3. Age");
            System.out.println("\t\t\t4. Contact");
            System.out.println("\t\t\t5. Exit");
            System.out.print("\t\t\tEnter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("\t\t\tName: " + card.getName());
                    break;
                case 2:
                    System.out.println("\t\t\tPAN No: " + card.getPanno());
                    break;
                case 3:
                    System.out.println("\t\t\tAge: " + card.getAge());
                    break;
                case 4:
                    System.out.println("\t\t\tContact: " + card.getContact());
                    break;
                case 5:
                    innerFlag = false;
                    break;
                default:
                    System.out.println("\t\t\tInvalid choice.");
            }
        } while (innerFlag);
    }

    public static void setUserInfo(Pancard card) {
        boolean innerFlag = true;
        do {
            System.out.println("\n\t\t\t1. Update Name");
            System.out.println("\t\t\t2. Update Age");
            System.out.println("\t\t\t3. Update Contact");
            System.out.println("\t\t\t4. Exit");
            System.out.print("\t\t\tEnter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter updated name: ");
                    sc.nextLine(); // flush newline
                    String name = sc.nextLine();
                    card.setName(name);
                    break;
                case 2:
                    System.out.print("Enter updated age: ");
                    int age = sc.nextInt();
                    card.setAge(age);
                    break;
                case 3:
                    System.out.print("Enter updated contact: ");
                    long contact = sc.nextLong();
                    card.setContact(contact);
                    break;
                case 4:
                    innerFlag = false;
                    break;
                default:
                    System.out.println("\t\t\tInvalid choice.");
            }
        } while (innerFlag);
    }
}

//
