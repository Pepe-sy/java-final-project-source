import java.util.Scanner;

public class Calculator_project{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        double num1;
        double num2;
        double result;
        int choice;


        do{ 
            System.out.println("-------Calculator-----");
            System.out.println("1.Additon");
            System.out.println("2.Subtraction");
            System.out.println("3.Multiplication");
            System.out.println("4.Division");
            System.out.println("5.Modulus");
            System.out.println("6.power");
            System.out.println("7.Exit");
            System.out.println("Enter your choice: ");
            choice=sc.nextInt();


            switch(choice){
                case 1:
                    System.out.println("Enter num1");
                     num1=sc.nextDouble();
                    System.out.println("Enter num2");
                     num2=sc.nextDouble();
                     result= num1  + num2;
                     System.out.println("Addition is: " + result);
                     break;


                case 2:
                    System.out.println("Enter num1");
                     num1=sc.nextDouble();
                    System.out.println("Enter num2");
                     num2=sc.nextDouble();
                     result= num1  - num2;
                     System.out.println("Subtraction is: " + result);
                     break;

                case 3:
                    System.out.println("Enter num1");
                     num1=sc.nextDouble();
                    System.out.println("Enter num2");
                     num2=sc.nextDouble();
                     result= num1  *  num2;
                     System.out.println("Multiplication is: " + result);
                     break;  
                     
                     
                case 4:
                    System.out.println("Enter num1");
                     num1=sc.nextDouble();
                    System.out.println("Enter num2");
                     num2=sc.nextDouble();
                     result= num1  / num2;
                     System.out.println("Division is: " + result);
                     break;   
                     
                     
                case 5:
                    System.out.println("Enter num1");
                     num1=sc.nextDouble();
                    System.out.println("Enter num2");
                     num2=sc.nextDouble();
                     result= num1  % num2;
                     System.out.println("Modulus is: " + result);
                     break;   
                     
                     
                case 6:
                    System.out.println("Enter num1");
                     num1=sc.nextDouble();
                    System.out.println("Enter num2");
                     num2=sc.nextDouble();
                     result=Math.pow(num1,num2);
                     System.out.println("Power is: " + result);
                     break;   
                     
                     
                case 7:
                   
                     System.out.println("Exit");
                     break; 
                     
                default:
                    System.out.println("Invalid choice");     

            }

        }
        while(choice !=0);
        sc.close();
    }
    

}