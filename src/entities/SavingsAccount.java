package entities;

public class SavingsAccount extends Account {

    private double interestRate;
    
    public SavingsAccount (){
    }

    public SavingsAccount(double interestRate, Integer number, String holder, Double balance) {
        super(number, holder, balance);
        this.interestRate = interestRate;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }
    
    public void UpdateBalance(){
        balance += balance * interestRate;
    }
    
    @Override
    public void withDraw(double amount){
        balance -= amount;
    }
}
