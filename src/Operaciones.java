import java.util.Scanner;

public class Operaciones {

    static final int MAX = 50;
    static final int[] PRECIOS_SERVICIOS = {25000, 60000, 30000};
    static final String[] NOMBRES_SERVICIOS = {"Corte de cabello", "Tinte", "Manicure"};
    static String[] nombres = new String[MAX];
    static int[] horas = new int[MAX];
    static int[] servicios = new int[MAX];
    static int cantidadReservas = 0;


    public static void agendarReserva(Scanner sc) {
        if (cantidadReservas >= MAX) {
            System.out.println("No se pueden agendar más reservas. Capacidad máxima alcanzada.");
            return;
        }

        String nombre = Validador.nombreValido(sc, "Ingrese el nombre del cliente: ");
        int hora = Validador.horaValidaDisponible(sc, "Ingrese la hora de la reserva (8-17): ", horas, cantidadReservas);
        int servicio = Validador.servicioValido(sc, "Ingrese el tipo de servicio (1-3): ");

        nombres[cantidadReservas] = nombre;
        horas[cantidadReservas] = hora;
        servicios[cantidadReservas] = servicio;
        cantidadReservas++;

        System.out.println("Reserva agendada exitosamente.");
    }

    public static void listarReservas() {
        if (cantidadReservas == 0) {
            System.out.println("No hay reservas agendadas.");
            return;
        }

        System.out.println("Listado de reservas:");
        for (int i = 0; i < cantidadReservas; i++) {
            System.out.println("Reserva " + (i + 1) + ": Nombre: " + nombres[i] + ", Hora: " + horas[i] + ", Servicio: " + servicios[i]);
        }
    }

    public static void cancelarReserva(Scanner sc) {
        if (cantidadReservas == 0) {
            System.out.println("No hay reservas para cancelar.");
            return;
        }
        listarReservas();
        int hora = Validador.horaValida(sc, "Ingrese la hora de la reserva a cancelar (8-17): ");
        for (int i = 0; i < cantidadReservas; i++) {
            if (horas[i] == hora) {
                for (int j = i; j < cantidadReservas - 1; j++) {
                    nombres[j] = nombres[j + 1];
                    horas[j] = horas[j + 1];
                    servicios[j] = servicios[j + 1];
                }
                cantidadReservas--;
                System.out.println("Reserva cancelada exitosamente.");
                return;
            }
        }
        System.out.println("No se encontró una reserva a la hora especificada.");
    }

    public static void reporteDelDia(Scanner sc) {
        if (cantidadReservas == 0) {
            System.out.println("No hay reservas para generar un reporte.");
            return;
        }

        int[] conteoServicios = new int[3]; 
        int totalCitas = cantidadReservas;
        int totalFacturado = 0;

        for (int i = 0; i < cantidadReservas; i++) {
            int servicioIndex = servicios[i] - 1;
            conteoServicios[servicioIndex]++;
            totalFacturado += PRECIOS_SERVICIOS[servicioIndex];
        }

        System.out.println("Reporte del día:");
        System.out.println("Total de citas: " + totalCitas);
        for (int i = 0; i < conteoServicios.length; i++) {
            System.out.println("Servicio " + (i + 1) + " (" + NOMBRES_SERVICIOS[i] + "): " + conteoServicios[i] + " citas");
        }
        System.out.println("Total facturado: $" + totalFacturado);
    }
}
