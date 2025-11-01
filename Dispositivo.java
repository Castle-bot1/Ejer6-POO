//Creador : Diego Castillo
//Fecha: 31/10/2025
//Descripción: Clase Dispositiva que representa nuestra clase abstracta

public abstract class Dispositivo implements Comparable<Dispositivo> {
    private String id;
    private String nombre;
    private double consumoElectrico;

    public Dispositivo(String id, String nombre, double consumoElectrico) {
        this.id = id;
        this.nombre = nombre;
        this.consumoElectrico = consumoElectrico;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getConsumoElectrico() {
        return consumoElectrico;
    }

    public void setConsumoElectrico(double consumoElectrico) {
        this.consumoElectrico = consumoElectrico;
    }

    //Son los métodos abstractos que cada tipo de dispositivo debe de implementar
    public abstract String getTipo();
    public abstract String getCapacidades();

    @Override
    public int compareTo(Dispositivo otro) {
        return Double.compare(this.consumoElectrico, otro.consumoElectrico);
    }

    @Override
    public String toString() {
        return String.format("ID: %s, Nombre: %s, Tipo: %s, Consumo Eléctrico: %.2f W, Capacidades: %s",
                id, nombre, getTipo(), consumoElectrico, getCapacidades());
    }
}