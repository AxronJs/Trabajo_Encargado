public class SueldoBase extends ConceptoSujetoRetencion {
    private int codigoNumerico;

    public SueldoBase(double importeBruto, double porcentajeRetencion, int codigoNumerico) {
        super(importeBruto, porcentajeRetencion);
        this.codigoNumerico = codigoNumerico;
    }

    public int getCodigoNumerico() {
        return codigoNumerico;
    }

    public void setCodigoNumerico(int codigoNumerico) {
        this.codigoNumerico = codigoNumerico;
    }
}