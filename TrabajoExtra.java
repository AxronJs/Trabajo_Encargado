public class TrabajoExtra extends ConceptoSujetoRetencion {
    private int horasExtra;
    private String justificacion; // "fin de proyecto", "guardia", "otros"
    private double impuestoEspecial;

    public TrabajoExtra(double importeBruto, double porcentajeRetencion, int horasExtra, String justificacion, double impuestoEspecial) {
        super(importeBruto, porcentajeRetencion);
        this.horasExtra = horasExtra;
        this.justificacion = justificacion;
        this.impuestoEspecial = impuestoEspecial;
    }

    public int getHorasExtra() {
        return horasExtra;
    }

    public void setHorasExtra(int horasExtra) {
        this.horasExtra = horasExtra;
    }

    public String getJustificacion() {
        return justificacion;
    }
    public void setJustificacion(String justificacion) {
        this.justificacion = justificacion;
    }

    public double getImpuestoEspecial() {
        return impuestoEspecial;
    }

    public void setImpuestoEspecial(double impuestoEspecial) {
        this.impuestoEspecial = impuestoEspecial;
    }

    @Override
    public double calcularImporteNeto() {
        double resp;
        double retencionEspecial;
        // super.calcularImporteNeto() ya devuelve el importeBruto menos la retención general
        resp=(this.importeBruto * this.impuestoEspecial) / 100.0;
        retencionEspecial = resp;
        return  super.calcularImporteNeto() - retencionEspecial;
    
    }
}