package src.gimnasio;
public class RegistroMensual extends Registro{

    @Override
    public Socio crearSocio(String nombre){
        return new SocioMensual(nombre);
    }
}
