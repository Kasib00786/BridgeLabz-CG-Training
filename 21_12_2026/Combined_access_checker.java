package Question;

import java.util.*;
public class Combined_access_checker {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int V=1;
		int E=2;
		int D=4;
		System.out.print("Code " + n+"-> ");
		String view= (n & V)!=0?"Yes" :"No";
		String edit=(n&E)!=0?"Yes":"No";
		String del=(n&D)!=0?"Yes":"No";
		System.out.print("View: "+view+" | Edit: "+edit+" | Delete: "+del);
	}

}
