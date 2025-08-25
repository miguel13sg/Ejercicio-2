import java.util.Scanner;

public class Main {
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        Controlador controlador = new Controlador(10, 10);
        //Creación de salones
        controlador.crearSalon(1, 50, 100.0, "Pequeño");
        controlador.crearSalon(2, 100, 200.0, "Mediano");
        controlador.crearSalon(3, 150, 300.0, "Grande");
        controlador.crearSalon(4, 80, 180.0, "Mediano");

        int opcion = 0;
        // Menú principal
        while(opcion != 4)
        {
            System.out.println("Sistema de Reservas");
            System.out.println("1. Ver Salones");
            System.out.println("2. Hacer una Solicitud de Reserva");
            System.out.println("3. Ver Lista de Espera");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = scanner.nextInt();
            scanner.nextLine(); // Consumir el salto de línea
            // Procesa las opciones y realiza lo solicitado
            if(opcion == 1)
            {
                Salon[] salones = controlador.getSalones();
                for(Salon s : salones)
                {
                    if(s != null)
                    {
                        System.out.println("Salon " + s.getNumero() + " | Tipo: " + s.getTipo() + " | Capacidad: " + s.getCapacidad() + " | Costo: " + s.getCosto() + " | Disponible: " + (s.isDisponible() ? "Sí" : "No"));
                    }
                }
            }
            else if(opcion == 2)
            {
                System.out.print("Nombre del Evento: ");
                String name = scanner.nextLine();
                System.out.print("Nombre del Encargado: ");
                String encargado = scanner.nextLine();
                System.out.print("Fecha (DDMMYYYY): ");
                double fecha = scanner.nextDouble();
                System.out.print("Horario (HHMM): ");
                double horario = scanner.nextDouble();
                System.out.print("Tipo de Evento (Regular/VIP): ");
                String tipoEvento = scanner.nextLine();
                System.out.print("¿La solicitud ha sido pagada? (true/false): ");
                boolean pagado = scanner.nextBoolean();

                Solicitud solicitud = new Solicitud(name, encargado, fecha, horario, tipoEvento, pagado);
                String resultado = controlador.asignarSalon(solicitud);
                System.out.println(resultado);
            }
            else if(opcion == 3)
            {
                Solicitud[] listaEspera = controlador.getListaEspera();
                System.out.println("Lista de Espera:");
                for(Solicitud s : listaEspera)
                {
                    if(s != null)
                    {
                        System.out.println("- Evento: " + s.getName() + " (" + s.getEncargado() + ")");
                    }
                }
            }
            else if(opcion == 4)
            {
                System.out.println("Saliendo del sistema...");
                scanner.close(); //Cierra el scanner
            }
            else
            {
                System.out.println("Opción no válida. Intente de nuevo.");
            }
        }
    }
}