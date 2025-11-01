//Creador : Diego Castillo
//Fecha: 31/10/2025
//Descripción: Clase SensorSuelo que representa un dispositivo de sensor de suelo

public class SensorSuelo extends Dispositivo {
    private String tipoSensor; //Ejemplo: "Humedad", "pH", etc.
    private double rangoMin;
    private double rangoMax;

    public SensorSuelo(String id, String nombre, double consumoElectrico, String tipoSensor, double rangoMin, double rangoMax) {
        super(id, nombre, consumoElectrico);
        this.tipoSensor = tipoSensor;
        this.rangoMin = rangoMin;
        this.rangoMax = rangoMax;
    }

    public String getTipoSensor() {
        return tipoSensor;
    }

    public void setTipoSensor(String tipoSensor) {
        this.tipoSensor = tipoSensor;
    }

    public double getRangoMin() {
        return rangoMin;
    }

    public void setRangoMin(double rangoMin) {
        this.rangoMin = rangoMin;
    }

    public double getRangoMax() {
        return rangoMax;
    }

    public void setRangoMax(double rangoMax) {
        this.rangoMax = rangoMax;
    }

    @Override
    public String getTipo() {
        return "Sensor de Suelo";
    }

    @Override
    public String getCapacidades() {
        return String.format("Mide %s (Rango: %.1f-%.1f)", tipoSensor, rangoMin, rangoMax);
    }
}
