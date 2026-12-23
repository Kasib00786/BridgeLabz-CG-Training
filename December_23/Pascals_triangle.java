package December_23;
import java.util.*;
public class Pascals_triangle {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Total Rows: ");
		int n=sc.nextInt();
		List<Integer> prev_row=new ArrayList<>();
		for(int i=0;i<n;i++){
			List<Integer> crr_row=new ArrayList<>();
			for(int j=0;j<=i;j++) {
				if(j==0 || j==i) {
					crr_row.add(1);
					System.out.print("1 ");
				}
				else {
					int val=prev_row.get(j-1)+prev_row.get(j);
					System.out.print(val+" ");
					crr_row.add(val);
				}
			}
			System.out.println();
			prev_row=crr_row;
		}
	}

}
