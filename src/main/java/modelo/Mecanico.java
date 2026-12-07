
package modelo;

import java.util.ArrayList;

public class Mecanico {
    
    private String codigo;
    private String nombre;
    private String especialidad;
    private String nivel;
    private int maxOrdenes;
    private String estado; 
    private ArrayList<Orden> ordenes;

    public Mecanico(String codigo, String nombre, String especialidad, String nivel, int maxOrdenes) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.especialidad = especialidad;
        this.nivel = nivel;
        this.maxOrdenes = maxOrdenes;
        this.estado = "DISPONIBLE";
        this.ordenes = new ArrayList<>();
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public String getNivel() {
        return nivel;
    }

    public int getMaxOrdenes() {
        return maxOrdenes;
    }

    public String getEstado() {
        return estado;
    }

    public ArrayList<Orden> getOrdenes() {
        return ordenes;
    }
 

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public void setNivel(String nivel) {
        this.nivel = nivel;
    }

    public void setMaxOrdenes(int maxOrdenes) {
        this.maxOrdenes = maxOrdenes;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
   
    @Override
    public String toString() {
        return "Mecanico{" + "codigo=" + codigo + ", nombre=" + nombre + ", especialidad=" + especialidad + ", nivel=" + nivel + ", maxOrdenes=" + maxOrdenes + ", estado=" + estado + '}';
    }
    
    
    
    
    
}
