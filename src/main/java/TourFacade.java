public class TourFacade {
    private FincaService finca;
    private GuiaService guia;
    private PagoService pago;
    private TransporteService transporte;

    public TourFacade(FincaService finca, GuiaService guia, PagoService pago, TransporteService transporte) {
        this.finca = new FincaService("Las Bailarinas");
        this.guia = new GuiaService("Juanito Alimaña", true);
        this.pago = new PagoService("Endeudado por viajar");
        this.transporte = new TransporteService("Motocicleta de una llanta");
    }

    public boolean reservarTourCompleto(String fincaId, String metodo, boolean bilingue){
        if(!finca.estaDisponible(fincaId)) return false;
        double monto = finca.getMonto(fincaId);
        if(!pago.procesarPago(monto,metodo)) return false;
        String transporte = this.transporte.asignarTransporte();
        String guia = this.guia.asignarGuia(bilingue);
        System.out.println("Tour listo.\n"+guia+"\n"+transporte);
        return true;
    }
}
