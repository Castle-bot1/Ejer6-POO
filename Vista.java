//Creador : Diego Castillo
//Fecha: 31/10/2025
//Descripción: Clase Vista que representa la interfaz de usuario para interactuar con el sistema

import java.util.List;
import java.util.Scanner;

public class Vista {
    private Scanner scanner;

    public Vista() {
        scanner = new Scanner(System.in);
    }

    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }

    public void mostrarMenu() {
        System.out.println("\n----------------------------------------------------------");
        System.out.println(  "-     SISTEMA DE GESTION DISPOSITIVOS IoT AGRICOLA       -");
        System.out.println(  "----------------------------------------------------------");
        System.out.println("1. Listar todos los dispositivos");
        System.out.println("2. Buscar dispositivo por ID");
        System.out.println("3. Buscar dispositivo por nombre");
        System.out.println("4. Mostrar todos los dispositivos con sus características");
        System.out.println("5. Ordenar dispositivos por consumo eléctrico");
        System.out.println("6. Agregar nuevo dispositivo");
        System.out.println("0. Salir");
        System.out.print("\nSeleccione una opción: ");
    }

    public int leerOpcion() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public String leerTexto(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }

    public double leerDouble(String prompt) {
        System.out.print(prompt);
        try {
            return Double.parseDouble(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public int leerInt(String prompt) {
        System.out.print(prompt);
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public boolean leerBoolean(String prompt) {
        System.out.print(prompt + " (s/n): ");
        String respuesta = scanner.nextLine();
        return respuesta.equalsIgnoreCase("s") || respuesta.equalsIgnoreCase("si");
    }

    public void mostrarDispositivos(List<Dispositivo> dispositivos) {
        if (dispositivos.isEmpty()) {
            System.out.println("\n No hay dispositivos registrados.");
            return;
        }

        System.out.println("\n" + "═".repeat(100));
        System.out.println("LISTA DE DISPOSITIVOS");
        System.out.println("═".repeat(100));
        
        for (int i = 0; i < dispositivos.size(); i++) {
            System.out.printf("%2d. %s%n", (i + 1), dispositivos.get(i));
        }
        System.out.println("═".repeat(100));
    }

    public void mostrarDispositivo(Dispositivo dispositivo) {
        if (dispositivo == null) {
            System.out.println("\n Dispositivo no encontrado.");
            return;
        }

        System.out.println("\n" + "═".repeat(100));
        System.out.println("INFORMACION DEL DISPOSITIVO");
        System.out.println("═".repeat(100));
        System.out.println(dispositivo);
        System.out.println("═".repeat(100));
    }

    public void mostrarEstadisticas(int cantidad, double consumoTotal) {
        System.out.println("\n--------------------------------------------------------");
        System.out.println("-                   ESTADISTICAS                       -");
        System.out.println("--------------------------------------------------------");
        System.out.printf("Total de dispositivos: %d%n", cantidad);
        System.out.printf("Consumo eléctrico total: %.2f W%n", consumoTotal);
        System.out.printf("Consumo promedio: %.2f W%n", cantidad > 0 ? consumoTotal / cantidad : 0);
    }

    public int mostrarMenuTipoDispositivo() {
        System.out.println("\n--- Seleccione el tipo de dispositivo ---");
        System.out.println("1. Sensor de Suelo");
        System.out.println("2. Estacion Meteorologica");
        System.out.println("3. Dron");
        System.out.println("4. Valvula de Riego");
        System.out.print("Opción: ");
        return leerOpcion();
    }

    public void cerrar() {
        scanner.close();
    }
}
