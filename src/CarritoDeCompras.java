public class CarritoDeCompras {
    private double total;

    public CarritoDeCompras(double total) {
        this.total = total;
    }

    // Acepta cualquier objeto que "sea un" MetodoPago
    public void realizarCheckOut(MetodoPago metodo) {
        metodo.procesarPago(total);
    }
}
