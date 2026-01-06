import java.util.Scanner;
public class Banks{
    public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    System.out.println("WELCOME IN OUR BANK");
    System.out.println("Are you a new person that wants to be a member of our bank?");
    System.out.println("Enter 1 for yes or 0 for no");
    int n=sc.nextInt();
    int pin1;
    int pin2;
    int pin=0;
    if(n==0){
    
    }
    else if(n==1){
        System.out.println("Create your account to be a member of our bank");
        String name=createAccountName(sc); 
        sc.nextLine();
        System.out.println("Create your pin:");
        pin1=createPinNumber(sc);
        pin2=verifyPin(sc);
        if(pin1==pin2){
            pin=pin2;
            System.out.println("your are officially a member of our account with your account name: "+name+" and your pin: "+pin2);
        }
        else{
                while(pin1!=pin2){
                    System.out.println("Incorrect pin try again");
                    pin2=verifyPin(sc);
                }
                System.out.println("your are officially a member of our account with your account name: "+name+" and your pin: "+pin2);
            }
    }        
    else{
        System.out.println("Your response is not among the options");
    }    
    
    double account=0;
    boolean continueTransactions;
    System.out.println( "Do you want to carryout other operations?"); 
    do{
    System.out.println("1-Deposit money");
    System.out.println("2-withdraw money");
    System.out.println("3-Borrow money");
    System.out.println("4-Check your account");
    System.out.println("5-Change your pin"); 
    System.err.println("6-Exit");

    int x=sc.nextInt();
    
    switch(x){
        case 1:
            int amount=bankDeposit(sc);
            pin1=createPinNumber(sc);
            if(pin1==pin){
                account=account+amount;
                System.out.println("Your account has been credited by "+amount);
                System.out.println("Your new balance is "+account);
                break;
            }    
            
        case 2:
            double remove=withdraw(sc);
            pin1=createPinNumber(sc);
            if(pin1==pin){
                if(remove<=account){
                    account=account-remove;
                    System.out.println(remove+" has been removed from your account");
                    System.out.println("Your new balance is: "+account);
                }
            }
            else{
                System.out.println("You do not have enough money in your account to withdraw "+remove);
            }
            break;
        case 3:
            double take=borrow(sc);
            if(account>=20000){
                System.out.println("The bank lent you "+take);
                account=account+take;
                System.out.println("Your new balance is: " +account);
            }
            else{
                System.out.println("your do not have enough money in your account for the bank to lent you this amount");
            }
            break;
        case 4:
            System.out.println("Enter your pin:");
            int p=sc.nextInt();
            if(p==pin){
                verifyAccount();
                System.out.println(+account);
            }
            else{
                System.out.println("Incorrect pin try back");
            }
            break;
        case 5:
            changePin();
            System.out.println("Entre your actual pin");
            int pn=sc.nextInt();
            pin2=verifyPin(sc);
            if(pin2==pn){
                System.out.println("Enter the information concerning your new pin");
                    pin1=createPinNumber(sc);
                    pin2=verifyPin(sc);
                    if(pin1==pin2){
                    System.out.println("Do you really want to modify your pin?");
                    System.out.println("Enter 1 for yes or 0 for no");
                    int w=sc.nextInt();
                    if(w==1){
                        System.out.println("New pin validated");
                        pin=pin2;
                    }
                    else if(w==0){
                        System.out.println("the old pin is maintained");
                    }
                    else{
                        System.out.println("Your entering is not among the options");
                    }
                }
            }
            else{
                System.out.println("Incorrect pin try again");
            }
            break;
            case 6:
            System.out.println("Thanks for using our service");
            break;
            default:
                System.out.println("Option not found among the list");
        }
        if(x!=6){
            System.out.println( "Do you want to carryout other operations?"); 
            System.out.println("Enter 1 for yes or 0 for no");
            continueTransactions=sc.nextInt()==1;
        }
        else {
            continueTransactions=false;
        }
    }    
        while(continueTransactions);
            
        
            
    }
    
    public static String createAccountName(Scanner sc){
        System.out.println("Enter your name:");
        String name=sc.nextLine();
        return name;
    }

    public static int createPinNumber(Scanner sc){
        System.out.println("Enter your pin:");
        int pin1 =sc.nextInt();
        return pin1;
    }

    public static int verifyPin(Scanner sc){
        System.out.println("Enter your pin again to confirm:"); 
        int pin2=sc.nextInt();
        return pin2;
    }

    public static int bankDeposit(Scanner sc){
        System.out.println("Enter the amount you want to deposit");
        int amount=sc.nextInt();
        return amount;
    }

    public static void verifyAccount(){
        System.out.println("The amount in your account is:");
    }

    public static double withdraw(Scanner sc){
        System.out.println("What amount do you want to withdraw?");
        double remove=sc.nextDouble();
        return remove;
    }

    public static double borrow(Scanner sc){
        System.out.println("what amount do you want to borrow?");
        double x=sc.nextDouble();
        return x;
    }

    public static void changePin(){
        System.out.println("Information concerning your actual pin must be collected:");
    }
    public static int usePin(Scanner sc){
        int p=sc.nextInt();
        return p;
    }

}  
            
    
        
    
