public abstract class Concepto {
    double importeBruto;
    public Concepto(double importeBruto) {
        this.importeBruto = importeBruto;
    }
    public double getImporteBruto() {
        return importeBruto;
    }
    public void setImporteBruto(double importeBruto) {
        this.importeBruto = importeBruto;
    }
    public abstract double calcularImporteNeto();
}   