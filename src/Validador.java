import java.util.Scanner;

public class Validador {

    public static int leerEntero(Scanner sc, String mensaje){
        while (true) {
            System.out.print(mensaje);
            if (sc.hasNextInt()) {
                int numero = sc.nextInt();
                sc.nextLine(); // Limpiar el buffer
                return numero;
            } else {
                System.out.println("Entrada inválida. Por favor, ingrese un número entero.");
                sc.nextLine(); // Limpiar el buffer
            }
        }

    }

    public static int horaValida(Scanner sc, String mensaje){
        while (true) {
            int hora = leerEntero(sc, mensaje);
            if (hora >= 8 && hora <= 17) {
                return hora;
            } else {
                System.out.println("Hora inválida. Por favor, ingrese un número entre 8 y 17.");
            }
        }
    }

    public static int horaValidaDisponible(Scanner sc, String mensaje, int[] horasReservadas, int cantidadReservas){
        while (true) {
            int hora = horaValida(sc, mensaje);
            boolean horaOcupada = false;
            for (int i = 0; i < cantidadReservas; i++) {
                if (horasReservadas[i] == hora) {
                    horaOcupada = true;
                    break;
                }
            }
            if (!horaOcupada) {
                return hora;
            }
            System.out.println("La hora " + hora + " ya está reservada. Por favor, elija otra hora.");
        }
    }

    public static String nombreValido(Scanner sc, String mensaje){
        while (true) {
            System.out.print(mensaje);
            String nombre = sc.nextLine();
            if (!nombre.trim().isEmpty()) {
                return nombre;
            } else {
                System.out.println("Nombre inválido. Por favor, ingrese un nombre no vacío.");
            }
        }
    }

    public static int servicioValido(Scanner sc, String mensaje){
        while (true) {
            int servicio = leerEntero(sc, mensaje);
            if (servicio >= 1 && servicio <= 3) {
                return servicio;
            } else {
                System.out.println("Servicio inválido. Por favor, ingrese un número entre 1 y 3.");
            }
        }
    }


}
