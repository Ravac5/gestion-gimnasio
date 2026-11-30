package src.gimnasio;
class SocioMensual extends Socio{
    private static final double monto = 40500.5;
    public SocioMensual(String nombre){
        super(nombre);
    }

    @Override
    public Pago cobrarCuota(String medio) {
        return new Pago(nombre, monto, medio);
    }

    @Override
    public String getTipoSocio() {
        return "Socio Mensual";
    }

}
