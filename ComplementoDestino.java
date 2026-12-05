public class ComplementoDestino extends Complemento {

    private String ciudad;
    private String sucursal;

    public ComplementoDestino(double importeBruto,
                              double porcentajeRetencion,
                              double impuestoEspecial,
                              String ciudad,
                              String sucursal) {

        super(importeBruto, porcentajeRetencion, impuestoEspecial);

        this.ciudad = ciudad;
        this.sucursal = sucursal;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public String getSucursal() {
        return sucursal;
    }

    public void setSucursal(String sucursal) {
        this.sucursal = sucursal;
    }
}
