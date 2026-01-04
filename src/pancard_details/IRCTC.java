package pancard_details;
import java.util.*;
public class IRCTC {
	static Scanner sidd = new Scanner(System.in);
	String password;
	String email;
	long phoneNumber;
	int username;
	
	
	
	IRCTC(String password)
	{
		this.password = password;
	}
	
	
	IRCTC(int  username, String password)
	{
		this(password);
		this.username = username;
	}
	
	
	IRCTC(String email, String password)
	{
		this(password);
		this.email = email;
		
	}
	
	IRCTC(long phoneNumber, String password)
	{
		this(password);
		this.phoneNumber = phoneNumber;
	}
	
	
	public static void main(String [] args)
	{
		System.out.println("1.username \n 2.email \n  3.phoneNumber");
		int choice  = sidd.nextInt();
		switch(choice)
		{
			case 1: {
				System.out.print("enter user name:");
				int usn = sidd.nextInt();
				System.out.print("enter password:");
				String pwd = sidd.next();
				IRCTC irctc = new IRCTC(usn , pwd);
				System.out.println(irctc.username);
				System.out.println(irctc.password);
				
			}
			break;
			
			case 2:
			{
				System.out.print("enter the email:");
				String email = sidd.next();
				System.out.println("enter the password");
				String pass = sidd.next();
				IRCTC irctc= new IRCTC(email , pass);
				System.out.println(irctc.phoneNumber);
				System.out.println(irctc.password);
				
			}
			break;
			case 3:
			{
				System.out.print("enter the phoneNumber:");
				long phn = sidd.nextLong();
				System.out.println("enter the password");
				String pass = sidd.next();
				IRCTC irctc= new IRCTC(phn , pass);
				System.out.println(irctc.phoneNumber);
				System.out.println(irctc.password);
				
			}
		}
		
	} 
	
	

}
