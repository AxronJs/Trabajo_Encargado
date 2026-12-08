public class Aplicaccion {
    public static void main(String[] args) {
        Aplicaccion app;
        app = new Aplicaccion();
        app.ejecutar();
    }
    public void ejecutar() {
        Empleado empleado1;
        ComplementoAntiguedad compAntiguedad;
        ComplementoCargo compCargo;
        ComplementoDestino compDestino;
        empleado1 = new Empleado("Carlos Perez", "72849102");

        compAntiguedad = new ComplementoAntiguedad(500.0, 10.0, 5.0, 4);
        compCargo = new ComplementoCargo(800.0, 10.0, 8.0, "Jefe de Area");
        compDestino = new ComplementoDestino(600.0, 10.0, 4.0, "Piura", "Sede Central");

        empleado1.agregarConcepto(compAntiguedad);
        empleado1.agregarConcepto(compCargo);
        empleado1.agregarConcepto(compDestino);
        System.out.println("=== DETALLE DE COMPLEMENTOS ===");
        System.out.println("Antiguedad (" + compAntiguedad.getNumeroAntiguedad() + " anios) - Neto: " + compAntiguedad.calcularImporteNeto());
        System.out.println("Cargo (" + compCargo.getCargo() + ") - Neto: " + compCargo.calcularImporteNeto());
        System.out.println("Destino (" + compDestino.getCiudad() + " - " + compDestino.getSucursal() + ") - Neto: " + compDestino.calcularImporteNeto());
        System.out.println();

        System.out.println("=== RESUMEN DEL EMPLEADO ===");
        empleado1.mostrar();
    }
}
