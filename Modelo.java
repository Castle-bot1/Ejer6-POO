//Creador : Diego Castillo
//Fecha: 31/10/2025
//Descripción: Clase Modelo que lleva la lógica

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Modelo {
    private List<Dispositivo> dispositivos;

    public Modelo() {
        dispositivos = new ArrayList<>();
    }

    //Método init el cual carga inicialmente con al menos 10 equipos diversos como se pedia en las instrucciones
    public void init() {
        // Sensores de suelo 
        dispositivos.add(new SensorSuelo("SS001", "Sensor Humedad A", 5.0, "Humedad", 0.0, 100.0));
        dispositivos.add(new SensorSuelo("SS002", "Sensor pH B", 4.5, "pH", 0.0, 14.0));
        dispositivos.add(new SensorSuelo("SS003", "Sensor Temp C", 6.0, "Temperatura", -20.0, 60.0));

        //Estaciones meteorológicas 
        dispositivos.add(new EstacionMeteorologica("EM001", "Estación Central", 25.0, true, true, true, true));
        dispositivos.add(new EstacionMeteorologica("EM002", "Estación Norte", 20.0, true, true, false, true));
        dispositivos.add(new EstacionMeteorologica("EM003", "Estación Sur", 22.0, true, false, true, false));

        //Drones 
        dispositivos.add(new Dron("DR001", "Dron Vigilancia", 150.0, 2.5, 5.0, false, true));
        dispositivos.add(new Dron("DR002", "Dron Fumigador", 200.0, 1.8, 10.0, true, true));

        //Válvulas de riego 
        dispositivos.add(new ValvulaRiego("VR001", "Válvula Sector A", 12.0, 50.0, "Solenoide", 80));
        dispositivos.add(new ValvulaRiego("VR002", "Válvula Sector B", 15.0, 75.0, "Motorizada", 100));
        dispositivos.add(new ValvulaRiego("VR003", "Válvula Principal", 18.0, 120.0, "Proporcional", 120));
    }

    public void agregarDispositivo(Dispositivo dispositivo) {
        dispositivos.add(dispositivo);
    }

    public List<Dispositivo> obtenerTodosDispositivos() {
        return new ArrayList<>(dispositivos);
    }

    public Dispositivo buscarPorId(String id) {
        for (Dispositivo d : dispositivos) {
            if (d.getId().equalsIgnoreCase(id)) {
                return d;
            }
        }
        return null;
    }

    public List<Dispositivo> buscarPorNombre(String nombre) {
        List<Dispositivo> resultado = new ArrayList<>();
        for (Dispositivo d : dispositivos) {
            if (d.getNombre().toLowerCase().contains(nombre.toLowerCase())) {
                resultado.add(d);
            }
        }
        return resultado;
    }

    public List<Dispositivo> obtenerDispositivosOrdenadosPorConsumo() {
        List<Dispositivo> copia = new ArrayList<>(dispositivos);
        Collections.sort(copia);
        return copia;
    }

    public int getCantidadDispositivos() {
        return dispositivos.size();
    }

    public double getConsumoTotal() {
        double total = 0.0;
        for (Dispositivo d : dispositivos) {
            total += d.getConsumoElectrico();
        }
        return total;
    }
}