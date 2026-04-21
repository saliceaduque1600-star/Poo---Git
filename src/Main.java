import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {


        CarritoDeCompras miCarrito = new CarritoDeCompras(349.99);
        MetodoPago miPaypal = new Paypal("angelito@aragon.com");

        System.out.println("--- Prueba Individual ---");
        miCarrito.realizarCheckOut(miPaypal);

        System.out.println("\n--- Prueba en Lote ---");
        List<MetodoPago> listaPagos = new ArrayList<>();

        listaPagos.add(new Paypal("fercho1804@gmail.com"));
        listaPagos.add(new TarjetaCredito("4540-0000-1111-2222"));
        listaPagos.add(new Paypal("senol_alex@yahoo.com"));

        for (MetodoPago pago : listaPagos) {
            pago.procesarPago(500.0);
            pago.reembolsar(50.0);
            System.out.println("--------------------");
        }
    }
}