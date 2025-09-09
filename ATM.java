import java.util.*;
class ATM{
    public static int user_pin;
    public static void main(String[] args){
        boolean running=true;
        Scanner sc = new Scanner(System.in);
    
        int balance=0;
        int pin=9805;
        System.out.println("\n==========Welcome to ATM!===========\n");
        int limit=0;
        int i=2;
        while(limit<3){
        System.out.println("Enter your PIN:");
        user_pin=sc.nextInt();
        if (pin==user_pin){
            limit=3;
        }else{
            System.out.println("\nIncorrect PIN(only "+ i+" attempts left).\n");
            i=i-1;
        limit=limit+1;
        }
        }
        if (pin == user_pin){
            while(running){
                System.out.println("\n==========MENU==========\n");
                System.out.println("1.Deposit");
                System.out.println("2.Withdraw");
                System.out.println("3.Check Balance");
                System.out.println("4.Exit");
                
                System.out.println("\nEnter your choice(1-4):");
                int choice=sc.nextInt();

                switch (choice){
                    case 1:
                        System.out.println("\nEnter how much you want to deposit:");
                        int deposit= sc.nextInt();
                        balance=balance+deposit;
                        System.out.println("\nDeposit Successful!");
                        System.out.println("Transaction complete.");
                        System.out.println("Current Balance:"+balance);
                        break;
                    case 2:
                        System.out.println("\nEnter Amount");
                        int withdraw=sc.nextInt();
                        if (withdraw > balance){
                            System.out.println("\nInsufficient Balance.");
                        }
                        else if (balance-withdraw<500){
                            System.out.println("\nMinimum Balance 500.You can't withdraw.");
                        }
                        else{

                            balance=balance-withdraw;
                            System.out.println("\nWithdrawal successful!");
                            System.out.println("Transaction complete.");
                            System.out.println("Current Balance: "+balance);
                        
                        }
                        break;
                    case 3:
                        System.out.println("\nYour Balance:"+balance);
                        break;
                    case 4:
                        System.out.println("\nThank you for using ATM.\n");
                        running=false;
                        break;
                    default:
                        System.out.println("\nInvalid input");
                }
            }
        }
        else{
            System.out.println("\nAccess denied.\nTry after 24hrs.");
        }
        

    }
}