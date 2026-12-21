package Question;
import java.util.*;
public class University_ending_score {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int b=sc.nextInt();
		int c=sc.nextInt();
		if(a<40 || b<40 || c<40) {
			System.out.println("Fail");
			return;
		}
		float p=(a+b+c)/3;
		float s=p/10;
		System.out.print("Percentage: "+p+"% | Scpre: "+s+"/10 | Standing: ");
		if(s>=8.5) {
			if(a>=50 && b>=50 && c>=50)
				System.out.print("First Division with Distinction");
			else
				System.out.print("First Division");
		}else if(s>=6.0)
			System.out.print("First Division");
		else
			System.out.print("Pass");
	}

}
