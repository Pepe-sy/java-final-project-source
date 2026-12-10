import java.util.Scanner;

public class ATM_project {
    
	public void balanceCheck(int balance) {
		System.out.println("My balance is  Rs "+ balance);
	}
	
	public double withDraw(double w) {
		System.out.println("Enter withdraw amount");
		
		double w = sc.nextInt();
        
        if(w <= balance){
           balance = balance - w;
           System.out.println("Money withdraw successfully");
           System.out.println("Balance is : " + balance);
       }
       else {
           System.out.println("Balance is insufficient");
       }
        return balance;
	}
	
	public double depOsit(double d) {
		 
		System.out.println("Enter amount to deposit");
         
		double d = sc.nextInt();
         
         balance = balance + d;
         
         return balance;
	}
	
	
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
    		   System.out.println(balanceCheck(balance));
                break;
       // Prompts for a withdrawal amount (w)
       
    	   case 2:
    		   System.out.println(withDraw(w));
                
               break;
        // Prompts for a deposit amount (d)   
        
    	   case 3:
    		   System.out.println(depOsit(d));
                break;
        //  Exit printing Thank you
       
    	   case 4:
                System.out.println("Thank you");
                break;
               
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
