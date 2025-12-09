
/*Exception Handling Problem
Bank Withdrawal Simulation
Create a custom exception InsufficientFundsException.
Create a class BankAccount with fields: accountNumber, balance.
Add a withdraw(double amount) method that:
Throws InsufficientFundsException if the amount > balance.
Deducts the amount otherwise.
In main, create an account, attempt withdrawals, and handle the exception gracefully.*/


class InsufficientFundsException extends Exception{
        InsufficientFundsException(String msg){
            super(msg);
        }
}
class Bank{
    private String accountNumber;
    private double balance = 0.0;

    public Bank(String accountNumber){
        this.accountNumber = accountNumber;
    }

    public void depositAmount(double amount){
            this.balance += amount;
            System.out.println("Deposit sucessfully "+amount);
            System.out.println("Your balance is "+this.balance);
    }
    public void withdrawAmount(double amount)throws InsufficientFundsException{
        if(amount > balance){
            throw new InsufficientFundsException("insuficent balance you cant withdraw");
        }
        else{
        this.balance -= amount;
        System.out.println("Withdraw succesfully "+amount);
        System.out.println("your balance is "+this.balance);
        }
    }
    public void dispaly(){
        System.out.println("Account number "+this.accountNumber);
        System.out.println("Account balance "+this.balance);
    }
   
}
class Test{
    public static void main(String args[]){
        Bank icici = new Bank("ICICI993710110005088");
        icici.dispaly();
        
        icici.depositAmount(2000);

       try{
        icici.withdrawAmount(20000);
       }
       catch(InsufficientFundsException e){
            System.out.println(e.getMessage());
       }

    }
}