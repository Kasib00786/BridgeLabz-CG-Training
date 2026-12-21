package Question;
import java.util.*;
public class Water_supply_bill {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
			int n=sc.nextInt();
			if(n<=20) {
				float c=n*15;
				float d=0;
				if(n<=15)
					d=100;
				System.out.print("\nUsage Charge: Rs"+c+" | Deduction: Rs"+d+" | Total: Rs"+(c-d));
			}else if(n<=50) {
				float c=(20*15)+((n-20)*28);
				System.out.print("\nUsage Charge: Rs"+c+" | Total: Rs"+c);
			}else {
				double c=(20*15)+(30*28)+((n-50)*42);
				double l=0;
				if(n>60)
					l=(c*0.12);
				System.out.print("\nUsage Charge: Rs"+c+" | Levy: Rs"+l+" | Total: Rs"+(c+l));
			}
	}
}
