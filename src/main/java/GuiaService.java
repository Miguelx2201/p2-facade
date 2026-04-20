public class GuiaService {
    private String nombreGuia;
    private boolean bilingue;

    public GuiaService(String nombreGuia, boolean bilingue) {
        this.nombreGuia = nombreGuia;
        this.bilingue = bilingue;
    }
    public void info(){
        System.out.println("El nombre del guia es: "+nombreGuia);
    }
    public String asignarGuia(boolean bilingue){
        String tipoGuia = bilingue ? "Bilingue" : "Español";
        return("Guia asignado\nGuia: "+nombreGuia+"\nTipo: "+tipoGuia);
    }
}
