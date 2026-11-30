package src.gimnasio;
class SocioAnual extends Socio{
    private static final double monto = 384000.5;
    public SocioAnual(String nombre){
        super(nombre);
    }

    @Override
    public Pago cobrarCuota(String medio) {
        return new Pago(nombre, monto, medio);
    }

    @Override
    public String getTipoSocio() {
        return "Socio Anual";
    }
}
