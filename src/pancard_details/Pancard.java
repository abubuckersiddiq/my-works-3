
package pancard_details;
import java.util.*;

public class Pancard {


private String name;
private String panno;
private int age;
private long contact;

Pancard(String user_name,String user_panno,int user_age,long user_contact){
name=user_name;
panno=user_panno;
age=user_age;
contact=user_contact;
}
public String getName(){
return name;
}
 public String getPanno(){
return panno;
}
 public int getAge(){
return age;
}
 public long getContact(){
return contact;
}

static Scanner sc=new Scanner(System.in);
public boolean doVerification()
{
System.out.print("\nEnter the contact no:");
long verify_contact=sc.nextLong();
if (verify_contact==contact)
{
System.out.print("Generated otp:");
int otp=new Random().nextInt(100000,999999);
System.out.print(otp);
System.out.print("\nEnter the otp:");
int enterotp=sc.nextInt();
if (otp==enterotp)
{
return true;
}
}
return false;
}



public void setName(String new_name){
if (doVerification())
{
name=new_name;
System.out.println("Name updated successfully");
}
else
System.out.println("verification failed");
}
public void setAge(int new_age){
if (doVerification())
{
age=new_age;
System.out.println("Age updated successfully");
}
else
System.out.println("verification failed");
}
public void setContact(long new_contact){
if (doVerification())
{
contact=new_contact;
System.out.println("Contact updated successfully");
}
else
System.out.println("verification failed");
}
}


