import java.util.Scanner;

public class Aplicaccion {

    public SueldoBase crearSueldoBase(Scanner sc) {
        double importeBruto;
        double porcentajeRetencion;
        int codigoNumerico;
        SueldoBase sb;

        System.out.print("Importe bruto: ");
        importeBruto = sc.nextDouble();
        System.out.print("Porcentaje de retencion (%): ");
        porcentajeRetencion = sc.nextDouble();
        System.out.print("Codigo numerico: ");
        codigoNumerico = sc.nextInt();
        sc.nextLine();

        sb = new SueldoBase(importeBruto, porcentajeRetencion, codigoNumerico);
        return sb;
    }

    public TrabajoExtra crearTrabajoExtra(Scanner sc) {
        double importeBruto;
        double porcentajeRetencion;
        int horasExtra;
        String justificacion;
        double impuestoEspecial;
        TrabajoExtra te;

        System.out.print("Importe bruto: ");
        importeBruto = sc.nextDouble();
        System.out.print("Porcentaje de retencion (%): ");
        porcentajeRetencion = sc.nextDouble();
        System.out.print("Horas extra: ");
        horasExtra = sc.nextInt();
        sc.nextLine();
        System.out.print("Justificacion (fin de proyecto / guardia / otros): ");
        justificacion = sc.nextLine();
        System.out.print("Impuesto especial (%): ");
        impuestoEspecial = sc.nextDouble();
        sc.nextLine();

        te = new TrabajoExtra(importeBruto, porcentajeRetencion, horasExtra, justificacion, impuestoEspecial);
        return te;
    }

    public TrabajoPuntual crearTrabajoPuntual(Scanner sc) {
        double importeBruto;
        String descripcion;
        int horasInvertidas;
        TrabajoPuntual tp;

        System.out.print("Importe bruto: ");
        importeBruto = sc.nextDouble();
        sc.nextLine();
        System.out.print("Descripcion: ");
        descripcion = sc.nextLine();
        System.out.print("Horas invertidas: ");
        horasInvertidas = sc.nextInt();
        sc.nextLine();

        tp = new TrabajoPuntual(importeBruto, descripcion, horasInvertidas);
        return tp;
    }

    public ComplementoAntiguedad crearComplementoAntiguedad(Scanner sc) {
        double importeBruto;
        double porcentajeRetencion;
        double impuestoEspecial;
        int numeroAntiguedad;
        ComplementoAntiguedad ca;

        System.out.print("Importe bruto: ");
        importeBruto = sc.nextDouble();
        System.out.print("Porcentaje de retencion (%): ");
        porcentajeRetencion = sc.nextDouble();
        System.out.print("Impuesto especial (%): ");
        impuestoEspecial = sc.nextDouble();
        System.out.print("Anios de antiguedad: ");
        numeroAntiguedad = sc.nextInt();
        sc.nextLine();

        ca = new ComplementoAntiguedad(importeBruto, porcentajeRetencion, impuestoEspecial, numeroAntiguedad);
        return ca;
    }

    public ComplementoCargo crearComplementoCargo(Scanner sc) {
        double importeBruto;
        double porcentajeRetencion;
        double impuestoEspecial;
        String cargo;
        ComplementoCargo cc;

        System.out.print("Importe bruto: ");
        importeBruto = sc.nextDouble();
        System.out.print("Porcentaje de retencion (%): ");
        porcentajeRetencion = sc.nextDouble();
        System.out.print("Impuesto especial (%): ");
        impuestoEspecial = sc.nextDouble();
        sc.nextLine();
        System.out.print("Cargo: ");
        cargo = sc.nextLine();

        cc = new ComplementoCargo(importeBruto, porcentajeRetencion, impuestoEspecial, cargo);
        return cc;
    }

    public ComplementoDestino crearComplementoDestino(Scanner sc) {
        double importeBruto;
        double porcentajeRetencion;
        double impuestoEspecial;
        String ciudad;
        String sucursal;
        ComplementoDestino cd;

        System.out.print("Importe bruto: ");
        importeBruto = sc.nextDouble();
        System.out.print("Porcentaje de retencion (%): ");
        porcentajeRetencion = sc.nextDouble();
        System.out.print("Impuesto especial (%): ");
        impuestoEspecial = sc.nextDouble();
        sc.nextLine();
        System.out.print("Ciudad: ");
        ciudad = sc.nextLine();
        System.out.print("Sucursal: ");
        sucursal = sc.nextLine();

        cd = new ComplementoDestino(importeBruto, porcentajeRetencion, impuestoEspecial, ciudad, sucursal);
        return cd;
    }

    public void ejecutar() {
        Scanner sc;
        String nombre;
        String dni;
        Empleado empleado;
        int opcion;
        Concepto concepto;

        sc = new Scanner(System.in);

        System.out.println("=== REGISTRO DE EMPLEADO ===");
        System.out.print("Nombre del empleado: ");
        nombre = sc.nextLine();
        System.out.print("DNI del empleado: ");
        dni = sc.nextLine();

        empleado = new Empleado(nombre, dni);
        opcion = -1;

        while (opcion != 0) {
            System.out.println("\n=== MENU DE CONCEPTOS ===");
            System.out.println("1. Agregar Sueldo Base");
            System.out.println("2. Agregar Trabajo Extra");
            System.out.println("3. Agregar Trabajo Puntual");
            System.out.println("4. Agregar Complemento Antiguedad");
            System.out.println("5. Agregar Complemento Cargo");
            System.out.println("6. Agregar Complemento Destino");
            System.out.println("7. Mostrar resumen y salario neto total");
            System.out.println("0. Salir");
            System.out.print("Elige una opcion: ");
            opcion = sc.nextInt();
            sc.nextLine();

            concepto = null;

            switch (opcion) {
                case 1:
                    concepto = crearSueldoBase(sc);
                    break;
                case 2:
                    concepto = crearTrabajoExtra(sc);
                    break;
                case 3:
                    concepto = crearTrabajoPuntual(sc);
                    break;
                case 4:
                    concepto = crearComplementoAntiguedad(sc);
                    break;
                case 5:
                    concepto = crearComplementoCargo(sc);
                    break;
                case 6:
                    concepto = crearComplementoDestino(sc);
                    break;
                case 7:
                    System.out.println("\n=== RESUMEN DEL EMPLEADO ===");
                    empleado.mostrar();
                    break;
                case 0:
                    System.out.println("\n=== RESUMEN FINAL ===");
                    empleado.mostrar();
                    System.out.println("Programa finalizado.");
                    break;
                default:
                    System.out.println("Opcion no valida. Intenta de nuevo.");
                    break;
            }

            if (concepto != null) {
                empleado.agregarConcepto(concepto);
                System.out.println("Concepto agregado. Importe neto: " + concepto.calcularImporteNeto());
            }
        }

        sc.close();
    }

    public static void main(String[] args) {
        Aplicaccion app;
        app = new Aplicaccion();
        app.ejecutar();
    }


}

