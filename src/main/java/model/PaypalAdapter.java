package model;

public class PaypalAdapter implements ProcesadorPago{
    private PaypalAPI paypalApi;

    public PaypalAdapter(PaypalAPI paypalApi) {
        this.paypalApi = paypalApi;
    }

    @Override
    public void procesarPago(double monto) {
        String amount = String.valueOf(monto);
        paypalApi.sendPayment(amount, "COP");
    }
}
