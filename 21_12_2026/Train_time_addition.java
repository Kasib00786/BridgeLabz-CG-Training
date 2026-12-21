package Question;
import java.util.*;
public class Train_time_addition {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Departure: ");
		String t = sc.next();
		String[] ti = t.split(":");
		int h = Integer.parseInt(ti[0]);
		int m = Integer.parseInt(ti[1]);
		System.out.print("Travel Duration: ");
		int tt = sc.nextInt();
		int total = (h * 60 + m) + tt;
		int days = total / 1440;
		int rem = total % 1440;
		int H = rem / 60;
		int M = rem % 60;
		System.out.printf("Arrival Time: %02d:%02d (+%d day)\n", H, M, days);
	}
}