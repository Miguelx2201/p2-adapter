package model;

public class Main {
    public static void main(String[] args) {
        //El API externo que no se puede cambiar.
        PaypalAPI paypalAPI = new PaypalAPI();

        //El adaptador traduce paypal a tu interfaz.
        ProcesadorPago pago = new PaypalAdapter(paypalAPI);

        //El sistema usa la interfaz. No sabe nada de PayPal
        pago.procesarPago(120);
        //Output: Paypal: $120.0 USD
    }
}
