//Creador : Diego Castillo
//Fecha: 31/10/2025
//Descripción: Clase Dron que representa un dispositivo accionable y registrable

public class Dron extends Dispositivo {
    private double autonomiaHoras;
    private double cargaMaximaKg;
    private boolean tieneRociadoParcelas;
    private boolean tieneCamaraMultiespectral;

    public Dron(String id, String nombre, double consumoElectrico, double autonomiaHoras, double cargaMaximaKg, boolean tieneRociadoParcelas, boolean tieneCamaraMultiespectral){
        super(id, nombre, consumoElectrico);
        this.autonomiaHoras = autonomiaHoras;
        this.cargaMaximaKg = cargaMaximaKg;
        this.tieneRociadoParcelas = tieneRociadoParcelas;
        this.tieneCamaraMultiespectral = tieneCamaraMultiespectral;
    }

    public double getAutonomiaHoras() {
        return autonomiaHoras;
    }

    public void setAutonomiaHoras(double autonomiaHoras) {
        this.autonomiaHoras = autonomiaHoras;
    }

    public double getCargaMaximaKg() {
        return cargaMaximaKg;
    }

    public void setCargaMaximaKg(double cargaMaximaKg) {
        this.cargaMaximaKg = cargaMaximaKg;
    }

    public boolean isTieneRociadoParcelas() {
        return tieneRociadoParcelas;
    }

    public void setTieneRociadoParcelas(boolean tieneRociadoParcelas) {
        this.tieneRociadoParcelas = tieneRociadoParcelas;
    }
    
    public boolean isTieneCamaraMultiespectral() {
        return tieneCamaraMultiespectral;
    }

    public void setTieneCamaraMultiespectral(boolean tieneCamaraMultiespectral) {
        this.tieneCamaraMultiespectral = tieneCamaraMultiespectral;
    }

    @Override
    public String getTipo() {
        return "Dron";
    }

    @Override
    public String getCapacidades() {
        StringBuilder caps = new StringBuilder();
        caps.append(String.format("Autonomía: %.1fh, Carga: %.1fkg", autonomiaHoras, cargaMaximaKg));
        
        if (tieneRociadoParcelas || tieneCamaraMultiespectral) {
            caps.append(" | Funciones: ");
            if (tieneRociadoParcelas) {
                caps.append("Rociado de parcelas");
            }
            if (tieneCamaraMultiespectral) {
                if (tieneRociadoParcelas) caps.append(", ");
                caps.append("Cámara multiespectral");
            }
        }
        
        return caps.toString();
    }
}
