package src.app;

import src.gimnasio.Socio;
import src.gimnasio.Registro;
import src.gimnasio.RegistroAnual;
import src.gimnasio.RegistroMensual;
import src.gimnasio.RegistroSemanal;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Main {
    private static List<Socio> registrados = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args){
        int opcion;
        Map<Integer, Registro> creadores = Map.of(
            1, new RegistroSemanal(),
            2, new RegistroMensual(),
            3, new RegistroAnual()
        );
        while (true){
            imprimirMenu();
            opcion = leerOpcion();
            if (opcion == 5){
                System.out.println("Hasta la proxima!");
                break;
            } else if (opcion == 4){
                listarSocios();
            } else if (opcion == 6){
                flujoDatos();
            } else {
                Registro creador = creadores.get(opcion);
                if (creador == null){
                    System.out.println("Opcion invalida");
                } else {
                    System.out.println("Ingrese nombre del socio");
                    String nombre = sc.nextLine();
                    if (nombre.isBlank()){
                        System.out.println("Nombre no valido!");
                        continue;
                    }
                    System.out.println("Ingrese el medio de pago");
                    String medio = sc.nextLine();
                    if (medio.isBlank()){
                        System.out.println("Medio no valido!");
                        continue;
                    }
                    Socio socio = creador.crearSocio(nombre);
                    registrados.add(socio);
                    socio.cobrarCuota(medio).imprimirFactura();
                }
            }
        }
    }

    private static void listarSocios(){
        if (registrados.isEmpty()){
            System.out.println("Lista vacia...");
        }
        for (Socio r : registrados){
            System.out.println("❥ Nombre de Socio: " + r.getNombre() + " | Tipo de socio: " + r.getTipoSocio());
        }
    }

    private static void imprimirMenu(){
        System.out.println("╭────────────────────────────────────────");
        System.out.println(" 1. Registrar Socio Semanal ");
        System.out.println(" 2. Registrar Socio Mensual ");
        System.out.println(" 3. Registrar Socio Anual ");
        System.out.println(" 4. Listar Socios Registrados ");
        System.out.println(" 5. Salir ");
        System.out.println(" 6. Demostracion de flujo (Debug) ");
        System.out.println(" ────────────────────────────────────────╯");
    }
    private static int leerOpcion() {
        try {
            return Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private static void flujoDatos(){
        Socio socio1 = new RegistroAnual().crearSocio("Matias Martinez");
        registrados.add(socio1);
        socio1.cobrarCuota("Tarjeta de debito").imprimirFactura();
        Socio socio2 = new RegistroSemanal().crearSocio("Julieta Vargas");
        registrados.add(socio2);
        socio2.cobrarCuota("Efectivo").imprimirFactura();;
        Socio socio3 = new RegistroMensual().crearSocio("Pedro Lopez");
        registrados.add(socio3);
        socio3.cobrarCuota("Transferencia Bancaria").imprimirFactura();;
        listarSocios();
        registrados.remove(socio1);
        registrados.remove(socio2);
        registrados.remove(socio3);
    }
}
