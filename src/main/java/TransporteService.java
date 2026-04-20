public class TransporteService {
    private String transporte;

    public TransporteService(String transporte) {
        this.transporte = transporte;
    }
    public void info(){
        System.out.println("Su transporte es: "+transporte);
    }
    public String asignarTransporte(){
        return("Su transporte asignado es"+transporte);
    }
}
