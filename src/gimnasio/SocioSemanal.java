package src.gimnasio;
class SocioSemanal extends Socio{
    private static final double monto = 15650.50;
    public SocioSemanal(String nombre){
        super(nombre);
    }

    @Override
    public Pago cobrarCuota(String medio) {
        return new Pago(nombre, monto, medio);
    }

    @Override
    public String getTipoSocio() {
        return "Socio Semanal";
    }
}
