//Creador : Diego Castillo
//Fecha: 31/10/2025
//Descripción: Clase Controlador que gestiona la interacción entre la vista y el modelo

import java.util.List;

public class Controlador {
    private Modelo modelo;
    private Vista vista;

    public Controlador(Modelo modelo, Vista vista) {
        this.modelo = modelo;
        this.vista = vista;
    }

    public void iniciar() {
        //Ejecuta carga inicial
        modelo.init();
        vista.mostrarMensaje("Sistema inicializado con exito.");
        vista.mostrarMensaje("Catalogo cargado con " + modelo.getCantidadDispositivos() + " dispositivos.");

        //Menú principal
        ejecutarMenuPrincipal();
    }

    private void ejecutarMenuPrincipal() {
        int opcion = -1;
        
        do {
            vista.mostrarMenu();
            opcion = vista.leerOpcion();

            switch (opcion) {
                case 1:
                    listarDispositivos();
                    break;
                case 2:
                    buscarPorId();
                    break;
                case 3:
                    buscarPorNombre();
                    break;
                case 4:
                    mostrarTodosConCaracteristicas();
                    break;
                case 5:
                    ordenarPorConsumo();
                    break;
                case 6:
                    agregarNuevoDispositivo();
                    break;
                case 0:
                    vista.mostrarMensaje("\n Gracias por usar el sistema. ¡Hasta pronto!");
                    break;
                default:
                    vista.mostrarMensaje("\n Opción inválida. Intente nuevamente.");
            }
        } while (opcion != 0);
    }

    private void listarDispositivos() {
        List<Dispositivo> dispositivos = modelo.obtenerTodosDispositivos();
        vista.mostrarDispositivos(dispositivos);
        vista.mostrarEstadisticas(modelo.getCantidadDispositivos(), modelo.getConsumoTotal());
    }

    private void buscarPorId() {
        String id = vista.leerTexto("\nIngrese el ID del dispositivo: ");
        Dispositivo dispositivo = modelo.buscarPorId(id);
        vista.mostrarDispositivo(dispositivo);
    }

    private void buscarPorNombre() {
        String nombre = vista.leerTexto("\nIngrese el nombre (o parte) del dispositivo: ");
        List<Dispositivo> resultados = modelo.buscarPorNombre(nombre);
        
        if (resultados.isEmpty()) {
            vista.mostrarMensaje("\nNo se encontraron dispositivos con ese nombre.");
        } else {
            vista.mostrarDispositivos(resultados);
        }
    }

    private void mostrarTodosConCaracteristicas() {
        List<Dispositivo> dispositivos = modelo.obtenerTodosDispositivos();
        vista.mostrarDispositivos(dispositivos);
    }

    private void ordenarPorConsumo() {
        List<Dispositivo> dispositivos = modelo.obtenerDispositivosOrdenadosPorConsumo();
        vista.mostrarMensaje("\n--- DISPOSITIVOS ORDENADOS POR CONSUMO ELECTRICO (menor a mayor) ---");
        vista.mostrarDispositivos(dispositivos);
    }

    private void agregarNuevoDispositivo() {
        int tipo = vista.mostrarMenuTipoDispositivo();
        
        if (tipo < 1 || tipo > 4) {
            vista.mostrarMensaje("\nTipo de dispositivo inválido.");
            return;
        }

        String id = vista.leerTexto("ID: ");
        String nombre = vista.leerTexto("Nombre: ");
        double consumo = vista.leerDouble("Consumo electrico (W): ");

        if (consumo < 0) {
            vista.mostrarMensaje("\nConsumo eléctrico inválido.");
            return;
        }

        Dispositivo nuevoDispositivo = null;

        switch (tipo) {
            case 1: //Sensor de Suelo
                String tipoSensor = vista.leerTexto("Tipo de sensor (humedad/pH/temperatura): ");
                double rangoMin = vista.leerDouble("Rango mínimo: ");
                double rangoMax = vista.leerDouble("Rango máximo: ");
                nuevoDispositivo = new SensorSuelo(id, nombre, consumo, tipoSensor, rangoMin, rangoMax);
                break;

            case 2: //Estación Meteorológica
                boolean temp = vista.leerBoolean("¿Mide temperatura?");
                boolean humedad = vista.leerBoolean("¿Mide humedad?");
                boolean precipitacion = vista.leerBoolean("¿Mide precipitación?");
                boolean viento = vista.leerBoolean("¿Mide viento?");
                nuevoDispositivo = new EstacionMeteorologica(id, nombre, consumo, temp, humedad, precipitacion, viento);
                break;

            case 3: //Dron
                double autonomia = vista.leerDouble("Autonomía (horas): ");
                double carga = vista.leerDouble("Carga máxima (kg): ");
                boolean rociado = vista.leerBoolean("¿Tiene función de rociado?");
                boolean camara = vista.leerBoolean("¿Tiene cámara multiespectral?");
                nuevoDispositivo = new Dron(id, nombre, consumo, autonomia, carga, rociado, camara);
                break;

            case 4: //Válvula de Riego
                double flujo = vista.leerDouble("Flujo (litros/min): ");
                String tipoValvula = vista.leerTexto("Tipo de válvula (solenoide/motorizada/proporcional): ");
                int presion = vista.leerInt("Presión máxima (PSI): ");
                nuevoDispositivo = new ValvulaRiego(id, nombre, consumo, flujo, tipoValvula, presion);
                break;
        }

        if (nuevoDispositivo != null) {
            modelo.agregarDispositivo(nuevoDispositivo);
            vista.mostrarMensaje("\nDispositivo agregado exitosamente.");
            vista.mostrarDispositivo(nuevoDispositivo);
        }
    }
}
