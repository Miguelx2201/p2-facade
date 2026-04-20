public class PagoService {
    private String metodoPago;

    public PagoService(String metodoPago) {
        this.metodoPago = metodoPago;
    }
    public void info() {
        System.out.println("Su metodo de pago es: "+metodoPago);
    }
    public boolean procesarPago(double monto, String metodo){
        System.out.println("Procesando pago: $ "+monto+ " con el metodo "+metodo);
        return true;
    }
}
