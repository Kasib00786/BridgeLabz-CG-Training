import java.util.Scanner;

public class Hotel_Room_Tariff {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char room = Character.toUpperCase(sc.next().charAt(0));
        int nights = sc.nextInt();
        boolean isPeak = sc.next().equalsIgnoreCase("Yes");
        boolean isWeekend = sc.next().equalsIgnoreCase("Yes");
        boolean hasBreakfast = sc.next().equalsIgnoreCase("Yes");
        double baseRate = 0;
        if (room == 'S') {
            baseRate = 2500;
        } else if (room == 'D') {
            baseRate = 4000;
        } else if (room == 'U') {
            baseRate = 7000;
        } else {
            System.out.println("Invalid room type");
            return;
        }
        double nightlyRate = baseRate;
        if (isPeak) {
            nightlyRate += baseRate * 0.25;
        }
        if (isWeekend) {
            nightlyRate += 500;
        }
        if (hasBreakfast) {
            nightlyRate += 350;
        }
        double total = nightlyRate * nights;
        System.out.printf("Nightly Rate : Rs %.2f%n", nightlyRate);
        System.out.printf("%d-Night Total: Rs %.2f%n", nights, total);
    }
}