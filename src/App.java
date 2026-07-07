import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        int opcion = 0;

        while(opcion != 5){
            Menu.verMenu();
            opcion = Menu.leerOpcion(sc);

            switch (opcion) {
                case 1:
                    Operaciones.agendarReserva(sc);
                    break;
                case 2:
                    Operaciones.listarReservas();
                    break;
                case 3:
                    Operaciones.cancelarReserva(sc);
                    break;
                case 4:
                    Operaciones.reporteDelDia(sc);
                    break;
                case 5:
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opción inválida. Por favor, ingrese un número entre 1 y 5.");
            }

        }
        sc.close();
    }
}
