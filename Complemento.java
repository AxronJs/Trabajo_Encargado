public abstract class Complemento extends ConceptoSujetoRetencion {

    private double impuestoEspecial;

    public Complemento(double importeBruto, double porcentajeRetencion, double impuestoEspecial) {
        super(importeBruto, porcentajeRetencion);
        this.impuestoEspecial = impuestoEspecial;
    }

    public double getImpuestoEspecial() {
        return impuestoEspecial;
    }

    public void setImpuestoEspecial(double impuestoEspecial) {
        this.impuestoEspecial = impuestoEspecial;
    }
    
    @Override
    public double calcularImporteNeto() {

        double neto;

        neto = super.calcularImporteNeto();

        double impuesto =
            getImporteBruto() * impuestoEspecial / 100;

        return neto - impuesto;
    }
}
