public class ComplementoAntiguedad extends Complemento {

    private int numeroAntiguedad;

    public ComplementoAntiguedad(double importeBruto, 
                                 double porcentajeRetencion, 
                                 double impuestoEspecial, 
                                 int numeroAntiguedad) {
        super(importeBruto, porcentajeRetencion, impuestoEspecial);
        this.numeroAntiguedad = numeroAntiguedad;
    }

    public int getNumeroAntiguedad() {
        return numeroAntiguedad;
    }

    public void setNumeroAntiguedad(int numeroAntiguedad) {
        this.numeroAntiguedad = numeroAntiguedad;
    }
}
