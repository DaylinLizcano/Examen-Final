
package modelo;


public class Orden {
    
    private int consecutivo;
    private String placa;
    private String cliente;
    private int cilindraje;
    private String especialidad;
    private Mecanico mecanico;
    private String estado;

    public Orden(int consecutivo, String placa, String cliente, int cilindraje, String especialidad, Mecanico mecanico, String estado) {
        this.consecutivo = consecutivo;
        this.placa = placa;
        this.cliente = cliente;
        this.cilindraje = cilindraje;
        this.especialidad = especialidad;
        this.mecanico = mecanico;
        this.estado = estado;
    }

    public int getConsecutivo() {
        return consecutivo;
    }

    public String getPlaca() {
        return placa;
    }

    public String getCliente() {
        return cliente;
    }

    public int getCilindraje() {
        return cilindraje;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public Mecanico getMecanico() {
        return mecanico;
    }

    public String getEstado() {
        return estado;
    }

    public void setConsecutivo(int consecutivo) {
        this.consecutivo = consecutivo;
    }

    public void setCilindraje(int cilindraje) {
        this.cilindraje = cilindraje;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return "Orden{" + "consecutivo=" + consecutivo + ", placa=" + placa + ", cliente=" + cliente + ", cilindraje=" + cilindraje + ", especialidad=" + especialidad + ", mecanico=" + mecanico + ", estado=" + estado + '}';
    }
    
    
    
}
