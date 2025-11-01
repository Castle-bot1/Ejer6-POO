//Creador : Diego Castillo
//Fecha: 31/10/2025
//Descripción: Clase Main que inicia la aplicación

public class Main {
    public static void main(String[] args) {
        System.out.println("----------------------------------------------------------");
        System.out.println("-           COOPERATIVA AGRO-TECNOLOGICA                 -");
        System.out.println("-          Gestión de Dispositivos de Campo              -");
        System.out.println("----------------------------------------------------------\n");

        
        Modelo modelo = new Modelo();
        Vista vista = new Vista();
        Controlador controlador = new Controlador(modelo, vista);

        // Iniciar el sistema
        controlador.iniciar();

        
        vista.cerrar();
    }
}
