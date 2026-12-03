public abstract class ConceptoLibre extends Concepto{
    String descripcion;
    int horasInvertidas;

    public ConceptoLibre(double importeBruto, String descripcion, int horasInvertidas) {
        super(importeBruto);
        this.descripcion = descripcion;
        this.horasInvertidas = horasInvertidas;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public int getHorasInvertidas() {
        return horasInvertidas;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setHorasInvertidas(int horasInvertidas) {
        this.horasInvertidas = horasInvertidas;
    }
    
    @Override
    public double calcularImporteNeto() {
        return this.importeBruto;
    }
}