package model;

public class PaypalAPI {
    public void sendPayment(String amount, String currency) {
        System.out.println("Paypal: $"+amount+" "+currency);
    }
}
