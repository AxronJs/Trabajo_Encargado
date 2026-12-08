public class TrabajoPuntual extends ConceptoLibre {

    // Constructor: pasa los datos a la clase padre ConceptoLibre
    public TrabajoPuntual(double importeBruto, String descripcion, int horasInvertidas) {
        super(importeBruto, descripcion, horasInvertidas);
    }

    // Como está libre de impuestos, el neto es igual al importe bruto
    public double calcularNeto() {
        return getImporteBruto(); 
    }
}