public abstract class ConceptoSujetoRetencion extends Concepto {
    double porcentajeRetencion;
    public ConceptoSujetoRetencion(double importeBruto, double porcentajeRetencion) {
        super(importeBruto);
        this.porcentajeRetencion = porcentajeRetencion;
    }
    
    public double getPorcentajeRetencion(){
        return porcentajeRetencion;
    }
    public void setPorcentajeRetencion(double porcentajeRetencion){
        this.porcentajeRetencion = porcentajeRetencion;
    }
    public double calcularRetencion(){
        double retencion;
        retencion = (this.importeBruto*this.porcentajeRetencion)/100;
        return retencion;
    }
    @Override 
    public double calcularImporteNeto(){
        double neto;
        neto = this.importeBruto-this.calcularRetencion();
        return neto;
    }
}
