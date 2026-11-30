package src.gimnasio;
public class Pago {
    private final double monto;
    private final String nombreSocio;
    private final String medio;

    public Pago(String nombreSocio, double monto, String medio){
        this.nombreSocio = nombreSocio;
        this.monto = monto;
        this.medio = medio;
    }

    public void imprimirFactura(){
        System.out.println("╭────────────────────────────────────────"); //╭╮╰╯ ────────
        System.out.println("  Socio: " + nombreSocio);
        System.out.println("  Monto pagado: " + monto);
        System.out.println("  Medio utilizado: " + medio);
        System.out.println(" ────────────────────────────────────────╯");
    }
}
