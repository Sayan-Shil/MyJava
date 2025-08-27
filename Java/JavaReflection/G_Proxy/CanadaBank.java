package JavaReflection.G_Proxy;

public class CanadaBank implements Bank {
    double amount;
    @Override
    public void deposit(double amount) {
        this.amount =amount;
        System.out.println("Deposited :" +amount);
    }
}
