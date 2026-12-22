package December_22;
import java.util.*;
public class Clockwise_warehouse {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n[][]=new int[3][3];
		for(int i=0;i<3;i++)
			for(int j=0;j<3;j++)
				n[i][j]=sc.nextInt();
		int t=0,b=2,l=0,r=2;
		ArrayList<Integer> ans=new ArrayList<>();
		while(t<=b && l<=r) {
			for(int i=l;i<=r;i++)
				ans.add(n[t][i]);
			t++;
			for(int i=t;i<=b;i++)
				ans.add(n[i][r]);
			r--;
			if(t<=b) {
				for(int i=r;i>=l;i--)
					ans.add(n[b][i]);
				b--;
			}
			if(l<=r) {
				for(int i=b;i>=t;i--)
					ans.add(n[i][l]);
				l++;
			}
		}
		System.out.print("\nSpiral Order: "+ans);
	}

}
