//Creador : Diego Castillo
//Fecha: 31/10/2025
//Descripción: Clase Válvula de Riego que representa un dispositivo accionable 

public class ValvulaRiego extends Dispositivo {
    private double flujoLitrosPorMinuto;
    private String tipoValvula; //solenoide, motorizada, proporcional
    private int presionMaximaPSI;

    public ValvulaRiego(String id, String nombre, double consumoElectrico,
                        double flujoLitrosPorMinuto, String tipoValvula, int presionMaximaPSI) {
        super(id, nombre, consumoElectrico);
        this.flujoLitrosPorMinuto = flujoLitrosPorMinuto;
        this.tipoValvula = tipoValvula;
        this.presionMaximaPSI = presionMaximaPSI;
    }

    public double getFlujoLitrosPorMinuto() {
        return flujoLitrosPorMinuto;
    }

    public void setFlujoLitrosPorMinuto(double flujoLitrosPorMinuto) {
        this.flujoLitrosPorMinuto = flujoLitrosPorMinuto;
    }

    public String getTipoValvula() {
        return tipoValvula;
    }

    public void setTipoValvula(String tipoValvula) {
        this.tipoValvula = tipoValvula;
    }

    public int getPresionMaximaPSI() {
        return presionMaximaPSI;
    }

    public void setPresionMaximaPSI(int presionMaximaPSI) {
        this.presionMaximaPSI = presionMaximaPSI;
    }

    @Override
    public String getTipo() {
        return "Válvula de Riego";
    }

    @Override
    public String getCapacidades() {
        return String.format("Abre/Cierra riego | Tipo: %s | Flujo: %.1f L/min | Presión máx: %d PSI",
                tipoValvula, flujoLitrosPorMinuto, presionMaximaPSI);
    }
}