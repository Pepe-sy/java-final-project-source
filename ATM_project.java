import java.util.Scanner;
import java.util.InputMismatchException; // to handle exception 
public class ATM_project {
    
	static Scanner sc = new Scanner(System.in);
   
	static double balance = 5000;
    
	// 1st method to check the balance
	public void balanceCheck() {
		
		System.out.println("My balance is  Rs "+ balance);
	}
	// 2nd method to manage the withdrawal request
	// Try and catch blocks to handle input mismatches 
	public static double withDraw() {
		
		System.out.println("Enter withdraw amount");
		
		try { 
			double w = sc.nextInt();
            
			if ( w <= 0 ) {
            	  System.out.println("Please enter an amount greater than 0");
              }
              else if(w <= balance){
              balance = balance - w;
                System.out.println("Money withdraw successfully");
                System.out.println("Balance is : " + balance);
              }
             else {
                System.out.println("Balance is insufficient");
            }
              
		} catch (InputMismatchException e){
        	 System.out.println("Invalid input ! Please enter a numeric amount.");
        	 sc.nextLine(); // Clears bad input from the scanner buffer
         }
        return balance;
	}
	// 3rd method to manage the deposit request 
	// Try and catch blocks to handle input mismatches 
	public static double depOsit() {
		 
		System.out.println("Enter amount to deposit");
         try { 
             double d = sc.nextInt();
        	
             if ( d <= 0 ) {
			   System.out.println("Please enter an amount greater than 0");
		      }
             else {
        	   balance = balance + d;
        	   System.out.println("Amount is deposited successfully: Rs " + balance);
             }
         } catch (InputMismatchException e) {
            	 System.out.println("Invalid input ! Please enter a numeric amount.");
            	 sc.nextLine();
             }
         
         return balance;
	}
	
	
	public static void main(String[] args) {
		
		int choice = 0; // Start at 0 so the while loop runs
		
		System.out.println("Enter choice");
		
		
		while (choice != 4) {
       
        	System.out.println("-------ATM_______");
            System.out.println("1. Check balance");
            System.out.println("2.Withdraw");
            System.out.println("3.Deposit");
            System.out.println("4.Exit");
            System.out.println("Enter choice: ");
    	   try {
    		   
    		  choice = sc.nextInt();
    		   switch(choice) {
       
    	   case 1:
    		   balanceCheck();
                break;
       
    	   case 2:
    		   withDraw();
                
               break;   
        
    	   case 3:
    		   depOsit();
                break;
       
    	   case 4:
                System.out.println("Thank you");
                break;
               
            default:
            	 System.out.println("Invalid choice. PLease enter 1-4.");
                break;
    	     }
		} catch(InputMismatchException e) {
    		   System.out.println("Invalid input, please enter a number (1-4)");
    		   sc.nextLine();
    	   }
	    }
    	   
    	  
       sc.close();    	  
     }
}

