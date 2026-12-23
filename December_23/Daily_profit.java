package December_23;
import java.util.*;
public class Daily_profit {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int p[]=new int[n];
		for(int i=0;i<n;i++)
			p[i]=sc.nextInt();
		int sum=p[0],max=p[0];
		for(int i=1;i<n;i++) {
			max=Math.max(p[i], p[i]+max);
			sum=Math.max(sum, max);
		}
		System.out.println(sum);
	}

}
