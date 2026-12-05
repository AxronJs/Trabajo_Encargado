import java.util.ArrayList;
import java.util.List;
public class Empleado {
    String nombre;
    String dni;
    List<Concepto> conceptos;
    public Empleado() {
        this.conceptos = new ArrayList<Concepto>();
    }
    public Empleado(String nombre, String dni) {
        this.nombre = nombre;
        this.dni = dni;
        this.conceptos = new ArrayList<Concepto>();
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getDni() {
        return dni;
    }
    public void setDni(String dni) {
        this.dni = dni;
    }
    public List<Concepto> getConceptos() {
        return conceptos;
    }
    public void setConceptos(List<Concepto> conceptos) {
        this.conceptos = conceptos;
    }
    public void agregarConcepto(Concepto c) {
        if (c != null) {
            this.conceptos.add(c);
        }
    }
    public double obtenerSalario() {
        double total;
        total = 0.0;
        for (Concepto c : this.conceptos) {
            total = total + c.calcularImporteNeto();
        }
        return total;
    }
    public void mostrar() {
        System.out.println("Empleado: " + this.nombre + " | DNI: " + this.dni);
        System.out.println("Cantidad de conceptos: " + this.conceptos.size());
        System.out.println("Salario neto total: " + this.obtenerSalario());
    }
}
