package src.gimnasio;
public abstract class Socio {
    protected final String nombre;

    public Socio(String nombre){
        this.nombre = nombre;
    }
    public abstract Pago cobrarCuota(String medio);
    public abstract String getTipoSocio();
    public String getNombre() { return nombre;}
}
