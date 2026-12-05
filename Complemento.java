public abstract class Complemento extends ConceptoSujetoRetencion {

    private double impuestoEspecial;

    public Complemento(double importeBruto,
                       double porcentajeRetencion,
                       double impuestoEspecial) {

        super(importeBruto, porcentajeRetencion);
        this.impuestoEspecial = impuestoEspecial;
    }

    public double getImpuestoEspecial() {
        return impuestoEspecial;
    }

    public void setImpuestoEspecial(double impuestoEspecial) {
        this.impuestoEspecial = impuestoEspecial;
    }

    public double calcularImporteNeto() {

        double neto;
        double impuesto;

        neto = super.calcularImporteNeto();

        impuesto = (getImporteBruto() * impuestoEspecial) / 100;

        neto = neto - impuesto;

        return neto;
    }
}
