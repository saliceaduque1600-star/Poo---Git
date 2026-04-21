public class Paypal implements MetodoPago{

    private String email;

    public Paypal(String email) {
        this.email = email;
    }

    @Override
    public void procesarPago(double monto) {
        System.out.println("PayPal: Cobrando $" + monto + " a la cuenta " + email);
    }

    @Override
    public void reembolsar(double monto) {
        System.out.println("PayPal: Reembolsando $" + monto + " a " + email);
    }
}


