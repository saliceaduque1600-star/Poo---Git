// Archivo: TarjetaCredito.java
public class TarjetaCredito implements MetodoPago {
    private String nroTarjeta;

    public TarjetaCredito(String nroTarjeta) {
        this.nroTarjeta = nroTarjeta;
    }

    @Override
    public void procesarPago(double monto) {
        System.out.println("Tarjeta: Cobrando $" + monto + " a la tarjeta " + nroTarjeta);
    }

    @Override
    public void reembolsar(double monto) {
        System.out.println("Tarjeta: Devolviendo $" + monto + " al banco.");
    }
}
