package new_task;
import java.util.*;

public class libraryCard {
	static Scanner sidd = new Scanner(System.in);
	private String name;
	private String CallID;
	private int BookIssued;
	private long phone;
	
	public libraryCard( String name, String CallID , int BookIssued , long phone )
	{
		this.name = name;
		this.CallID = CallID;
		this.BookIssued = BookIssued;
		this.phone = phone;
	}
	
	
	//Getter method data type is required no void , non- argument 
	
	public String getname()
	{
		return name;
	}
	public String getCallID()
	{
		return CallID;
	}
	public int gerBookIssued()
	{
		return BookIssued;
	}
	public long getphone()
	{
		return phone;
	}
	
	//Setter method void and parameterized
	
	public void setname(String name)
	{
		if(doverification())
		{
			
				this.name = name;
				System.out.println("Name updated Successfully");
			}
			else
			{
				System.out.println("Verification Failed");
				
			}
			
		}
		
		
		public void setCallID(String CallID)
		{
			if(doverification())
			{
				
					this.CallID = CallID;
					System.out.println("ID updated Successfully");
				}
				else
				{
					System.out.println("Verification Failed");
					
				}
				
			}
			
			public void setBookIssued(int BookIssued)
			{
				if(doverification())
				{
					
						this.BookIssued = BookIssued;
						System.out.println("ID updated Successfully");
					}
					else
					{
						System.out.println("Verification Failed");
						
					}
					
			}
				
				public void setphone(long phone)
				{
					if(doverification())
					{
						
							this.phone  = phone;
							System.out.println("ID updated Successfully");
						}
						else
						{
							System.out.println("Verification Failed");
							
						}
						
					}
					
				
				public boolean doverification()
				{
					System.out.println("\t\t\t enter your contact number:");
					int verify_contact = sidd.nextInt();
					if (phone  == verify_contact)
					{
						int otp = new Random().nextInt(100000 , 999999);
						System.out.println("\t\t\t"+ otp);
						System.out.println("\t\t\t Enter your OTP:");
						int verify_otp = sidd.nextInt();
						if (verify_otp == otp)
						{
							return true;
						}
						
					}
					
					return false;
				}
	

}
