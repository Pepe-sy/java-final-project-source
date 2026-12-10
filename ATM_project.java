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
        
       try {
       
    	   int choice = sc.nextInt();
        
        // Depending on the number entered, the code executes one of four paths
       
    	   switch(choice){
          
        // Displays the current balance (5000)
       
    	   case 1:
                System.out.println("My balance is  Rs "+ balance);
                break;
       // Prompts for a withdrawal amount (w)
       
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
        // Prompts for a deposit amount (d)   
        
    	   case 3:
                System.out.println("Enter amount to deposit");
                int d = sc.nextInt();
                
                balance = balance + d;
                
                System.out.println("Amount is deposited Successfully: Rs" + balance);
                break;
        //  Exit printing Thank you
       
    	   case 4:
                System.out.println("Thank you");
                break;
            // If the user enters any number other than 1–4, it prints "Invalid choice"    
            default:
            	
                System.out.println("Invalid choice");
                break;
    	   }
    	   catch(InputMismatchException e) {
    		   System.out.println("Invalid input, please enter a number between 1 and 4");
    	   }
    	   
    	   finally {
    		   sc.close();    	  
    		   }


        }
    }
}
