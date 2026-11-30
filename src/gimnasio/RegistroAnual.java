package src.gimnasio;
public class RegistroAnual extends Registro{

    @Override
    public Socio crearSocio(String nombre){
        return new SocioAnual(nombre);
    }
}
