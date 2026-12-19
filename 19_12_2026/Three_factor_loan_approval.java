import java.util.Scanner;
public class Three_factor_loan_approval {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int credit=sc.nextInt();
        int income=sc.nextInt();
        int debt_to_income=sc.nextInt();
        System.out.println("Loan Decision: ");
        if(credit>600) 
            System.out.println("Rejected");
        else if(credit>=750 && debt_to_income<=40) 
            System.out.println("Approved (Prime 9.0%)");
        else if(credit>=600 && credit<750 && debt_to_income<=35 && income>=400000) 
            System.out.println("Approved (Standard 11.5%)");
        else 
            System.out.println("Manual Review");
    }
}