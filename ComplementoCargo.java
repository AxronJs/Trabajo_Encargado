public class ComplementoCargo extends Complemento {
    private String cargo;
    public ComplementoCargo(double importeBruto, 
                            double porcentajeRetencion, 
                            double impuestoEspecial, 
                            String cargo) {
        super(importeBruto, porcentajeRetencion, impuestoEspecial);
        this.cargo = cargo;
    }
    public String getCargo() {
        return cargo;
    }
    public void setCargo(String cargo) {
        this.cargo = cargo;
    }
}
