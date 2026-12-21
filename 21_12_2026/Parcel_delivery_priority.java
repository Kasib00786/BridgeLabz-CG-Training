package Question;
import java.util.*;
public class Parcel_delivery_priority {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Fragile: ");
		String f=sc.next();
		System.out.print("Perishable: ");
		String p=sc.next();
		System.out.print("Express: ");
		String e=sc.next();
		System.out.print("Distance: ");
		int d=sc.nextInt();
		int points=0;
		if(f.equalsIgnoreCase("Yes"))
			points+=40;
		if(p.equalsIgnoreCase("Yes"))
			points+=50;
		if(e.equalsIgnoreCase("Yes"))
			points+=30;
		if(d>200)
			points+=20;
		String tier="";
		if(points>=80)
			tier="Tier-1 Urgent";
		else if(points>=40)
			tier="Tier-2 Fast";
		else
			tier="Tier-3 Standard";
		System.out.printf("\nPriority Score: %d | Tier: %s",points,tier);
	}
	
}
