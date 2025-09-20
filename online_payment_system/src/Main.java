abstract class Payment{
    abstract void processPayment(double amount);
    void paymentSuccess(){
        System.out.println("Payment completed successfully!");
    }
}
class CreditCardPayment extends Payment{
    public void processPayment(double n){
        System.out.println("Processing credit card payment of $"+n);
    }
}
class MobileBankingPayment extends Payment{
    public void processPayment(double n){
        System.out.println("Processing mobile banking payment of $"+n);
}
}
public class Main {
    public static void main(String[] args){
        CreditCardPayment credit = new CreditCardPayment();
        MobileBankingPayment app = new MobileBankingPayment();

        credit.processPayment(500);
        app.processPayment(250);
        app.paymentSuccess();

    }
}
