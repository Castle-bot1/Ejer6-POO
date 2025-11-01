//Creador : Diego Castillo
//Fecha: 31/10/2025
//Descripción: Clase EstacionMeteorologica que representa una estación meteorológica

public class EstacionMeteorologica extends Dispositivo {
    private boolean mideTemperatura;
    private boolean mideHumedad;
    private boolean midePrecipitacion;
    private boolean mideViento;

    public EstacionMeteorologica(String id, String nombre, double consumoElectrico, boolean mideTemperatura, boolean mideHumedad, boolean midePrecipitacion, boolean mideViento) {
        super(id, nombre, consumoElectrico);
        this.mideTemperatura = mideTemperatura;
        this.mideHumedad = mideHumedad;
        this.midePrecipitacion = midePrecipitacion;
        this.mideViento = mideViento;
    }

    public boolean isMideTemperatura() {
        return mideTemperatura;
    }

    public void setMideTemperatura(boolean mideTemperatura) {
        this.mideTemperatura = mideTemperatura;
    }

    public boolean isMideHumedad() {
        return mideHumedad;
    }

    public void setMideHumedad(boolean mideHumedad) {
        this.mideHumedad = mideHumedad;
    }

    public boolean isMidePrecipitacion() {
        return midePrecipitacion;
    }

    public void setMidePrecipitacion(boolean midePrecipitacion) {
        this.midePrecipitacion = midePrecipitacion;
    }

    public boolean isMideViento() {
        return mideViento;
    }

    public void setMideViento(boolean mideViento) {
        this.mideViento = mideViento;
    }

    @Override
    public String getTipo() {
        return "Estación Meteorológica";
    }

    @Override
    public String getCapacidades() {
        StringBuilder caps = new StringBuilder("Mide: ");
        boolean primera = true;

    if (mideTemperatura) {
        caps.append("Temperatura");
        primera = false;
    }

    if (mideHumedad) {
        if (!primera) caps.append(", ");
        caps.append("Humedad");
        primera = false;
    }

    if (midePrecipitacion) {
        if (!primera) caps.append(", ");
        caps.append("Precipitación");
        primera = false;
    }
    if (mideViento) {
        if (!primera) caps.append(", ");
        caps.append("Viento");
    }

    return caps.toString();
    }
}
