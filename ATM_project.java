import java.util.Scanner;

public class ATM_project {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        

        int balance = 5000;
        
        System.out.println("-------ATM_______");
        System.out.println("1. Check balance");
        System.out.println("2.Withdraw");
        System.out.println("3.Deposit");
        System.out.println("4.Exit");

        System.out.println("Enter choice");
        
        int choice = sc.nextInt();
        
        // Depending on the number entered, the code executes one of four paths
        switch(choice){
            
        case 1:
                System.out.println("My balance is  Rs "+ balance);
                break;
           
        case 2:
                System.out.println("Enter withdraw amount");
                int w = sc.nextInt();
               
                if(w <= balance){
                   balance = balance - w;
                   System.out.println("Money withdraw successfully");
                   System.out.println("Balance is : " + balance);
               }
               else{
                   System.out.println("Balance is insufficient");
               }
               break;
            
        case 3:
                System.out.println("Enter amount to deposit");
                int d = sc.nextInt();
                
                balance = balance + d;
                
                System.out.println("Amount is deposited Successfully: Rs" + balance);
                break;
           
        case 4:
                System.out.println("Thank you");
                break;
                
            default:
            	
                System.out.println("Invalid choice");
                break;


        }
    }
}
