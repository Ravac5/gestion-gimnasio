# Gimnasio: registro de socios con Factory Method

Trabajo de la **Evaluación Global Integradora (EGI)** de *Diseño de Software*
(Tecnicatura Universitaria en Desarrollo de Software, ITU - UNCuyo, Sede Este).

- **Patrón de diseño:** Factory Method
- **Lenguaje:** Java
- **Modalidad:** individual

## Descripción del problema

Un gimnasio ofrece tres tipos de membresía: **semanal**, **mensual** y **anual**.
Cada vez que se registra un socio hay que crear el tipo de socio correcto y cobrarle
la cuota que le corresponde, emitiendo la factura.

Sin patrones, el código cliente tendría que decidir con `if/else` o `switch` qué clase
concreta instanciar. Eso lo acopla a todos los tipos de socio y obliga a modificarlo cada vez
que aparece una membresía nueva.

Con **Factory Method**, el cliente trabaja solo con las abstracciones `Registro` y `Socio`.
Cada creador concreto decide qué producto instanciar.

## Estructura del patrón

| Rol del patrón      | Clase                                                        |
|---------------------|--------------------------------------------------------------|
| Creador abstracto   | `Registro` (método fábrica `crearSocio`)                     |
| Creadores concretos | `RegistroSemanal`, `RegistroMensual`, `RegistroAnual`        |
| Producto abstracto  | `Socio`                                                      |
| Productos concretos | `SocioSemanal`, `SocioMensual`, `SocioAnual`                 |
| Cliente             | `Main`                                                       |
| Clase auxiliar      | `Pago` (comprobante generado al cobrar la cuota)             |

Los productos concretos son *package-private*: el cliente no puede hacer `new SocioSemanal()`
y solo accede a ellos a través de los creadores.

### Cuotas

| Tipo de socio | Monto        |
|---------------|--------------|
| Semanal       | $15.650,50   |
| Mensual       | $40.500,50   |
| Anual         | $384.000,50  |

## Estructura del proyecto

```
src/
├── app/
│   └── Main.java
└── gimnasio/
    ├── Registro.java
    ├── RegistroSemanal.java
    ├── RegistroMensual.java
    ├── RegistroAnual.java
    ├── Socio.java
    ├── SocioSemanal.java
    ├── SocioMensual.java
    ├── SocioAnual.java
    └── Pago.java
```

## Requisitos

- **JDK 11 o superior** (se usa `Map.of`, disponible desde Java 9).

## Cómo compilar y ejecutar

Desde la raíz del proyecto (la carpeta que contiene `src/`):

```bash
# Compilar
javac -d out src/app/*.java src/gimnasio/*.java

# Ejecutar
java -cp out src.app.Main
```

En Windows (PowerShell o CMD) los comandos son los mismos.

## Uso

Al ejecutar aparece un menú por consola:

```
1. Registrar Socio Semanal
2. Registrar Socio Mensual
3. Registrar Socio Anual
4. Listar Socios Registrados
5. Salir
6. Demostracion de flujo (Debug)
```

Para registrar un socio se ingresa el nombre y el medio de pago. El programa crea el socio
con el creador correspondiente, le cobra la cuota e imprime la factura.

Ejemplo:

```
Ingrese nombre del socio
Ana Pérez
Ingrese el medio de pago
Tarjeta
╭────────────────────────────────────────
  Socio: Ana Pérez
  Monto pagado: 40500.5
  Medio utilizado: Tarjeta
 ────────────────────────────────────────╯
```

## Cómo agregar un nuevo tipo de socio

1. Crear `SocioTrimestral extends Socio` con su monto y su tipo.
2. Crear `RegistroTrimestral extends Registro` cuyo `crearSocio` devuelva el nuevo socio.
3. Registrar el creador en el mapa `creadores` de `Main` y agregar la opción al menú.

`Socio`, `Registro` y el resto de las clases existentes no se modifican
(principio Abierto/Cerrado). Solo cambia `Main`, que expone la opción al usuario.

## Diagrama de clases

El diagrama UML está en el documento de entrega (Sección II).

## Autor

*Agustin Morales* - Tecnicatura Universitaria en Desarrollo de Software, ITU - UNCuyo
