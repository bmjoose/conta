package application;

import entities.Account;
import entities.BusinessAccount;
import entities.SavingsAccount;

public class Program {

    public static void main(String[] args) {

        Account acc = new Account(1001, "Alex", 0.0);
        BusinessAccount bacc= new BusinessAccount(500.00, 1002, "Maria",0.0);
        
        // UPCASTING
        
        Account acc1 = bacc;
        Account acc2 = new BusinessAccount(200.00, 1003, "Bob",0.0);
        Account acc3 = new SavingsAccount(0.001, 1004, "Annna", 0.0);
         
        // DOWNCASTING
        
        BusinessAccount acc4 = (BusinessAccount)acc2;
        acc4.loan(100.0);
        
        // BusinessAccount acc5 = (BusinessAccount)acc3;
        
        if (acc3 instanceof BusinessAccount){
            BusinessAccount acc5 = (BusinessAccount)acc3;
            acc5.loan(200);
            System.out.println("Loan!");
        }
        
        if (acc3 instanceof SavingsAccount){
            SavingsAccount acc5 = (SavingsAccount)acc3;
            acc5.UpdateBalance();
            System.out.println("Uptade");
        }
        
    }
    
}
