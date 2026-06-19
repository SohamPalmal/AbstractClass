package abstractClass;

public class PaymentMain {
    public static void main(String[] args) {
        Payment payment = new PhonePe(); // upcasting
        payment.makePayment(12345.67);
        Payment payment1 = new GooglePay(); // upcasting
        payment1.makePayment(45000.89);
    }
}

abstract class Payment {
    void transaction(){
        System.out.println("Transaction in process");
    }
    abstract void makePayment(double amt);
}
class CreditCard extends Payment {
    public void makePayment(double amt){
        transaction();
        System.out.println("Payment of " + amt + " made through Credit card");
    }
}

class GooglePay extends Payment {
    public void makePayment(double amt){
        transaction();
        System.out.println("Payment of " + amt + " made through GooglePay");
    }
}

class PhonePe extends Payment {
    public void makePayment(double amt){
        transaction();
        System.out.println("Payment of " + amt + " made through PhonePay");
    }
}