package src.gimnasio;
public class RegistroSemanal extends Registro{

    @Override
    public Socio crearSocio(String nombre){
        return new SocioSemanal(nombre);
    }
}
