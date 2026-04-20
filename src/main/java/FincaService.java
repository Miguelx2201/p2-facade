public class FincaService {
    private String nombre;
    private double monto;

    public FincaService(String nombre) {
        this.nombre = nombre;
    }

    public double getMonto(String fincaId) {
        return monto;
    }

    public void info(){
        System.out.println("El nombre de la finca es: "+nombre);
    }
    public boolean estaDisponible(String fincaId){
        System.out.println("Verificando disponibilidad...");
        return true;
    }
}
