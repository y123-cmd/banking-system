public class SimpleBank {
    double balance = 0.0;
    void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited:" + amount);
        } else {
            System.out.println("amount must be positive");
        }
    }
    public static void main(String[]args){
       SimpleBank amount = new SimpleBank();
       amount.deposit(1000);
        }

    }


