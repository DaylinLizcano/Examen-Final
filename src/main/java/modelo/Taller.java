package modelo;

import java.util.ArrayList;

/**
 * Clase contenedora del sistema: implemente aqui la logica.
 * Use ArrayList para guardar los objetos. Cree en el paquete modelo las demas clases que necesite.
 * NO cambie el nombre ni los parametros de estos metodos: el controlador los usa tal cual.
 */
public class Taller {
    
    private ArrayList<Orden> ordenes;
    private ArrayList<Mecanico> mecanicos;
    int consecutivo;
    
    public Taller(){
        this.ordenes = new ArrayList<>();
        this.mecanicos = new ArrayList<>();
        this.consecutivo = consecutivo;
    }
    
    //METODOS PRIVADOS 
    
    private Mecanico buscarMecanico(String codigo){
        for(Mecanico m: mecanicos){
            if(m.getCodigo().equalsIgnoreCase(codigo)){
                return m;
            }
        }
        return null;
    }
    
    private Orden buscarOrden(String placa){
        for(Orden o: ordenes){
            if(o.getPlaca().equalsIgnoreCase(placa)){
                return o;
            }
        }
        return null;
    }
    
    private int cantidadOrdenes(String placa){
        int contador = 0;
        for()
    }

    // RF1. Mecanicos - boton "Registrar mecanico"
    public String registrarMecanico(String codigo, String nombre, String especialidad, String nivel, int maxOrdenes) {
        
        if(codigo == null || codigo.isEmpty() || nombre == null || nombre.isEmpty()){
            return "ERROR: el codigo y el nombre son obligatorios";
        }
        
        if(buscarMecanico(codigo) != null){
            return "ERROR: " + codigo + " ya existe";
        }
        
        if(maxOrdenes < 1 || maxOrdenes > 8){
            return "ERROR: las ordenes van de 1 a 8";
        }
        
        Mecanico nuevo = new Mecanico(codigo, nombre, especialidad, nivel, maxOrdenes);
        mecanicos.add(nuevo);
        
        return "registrarMecanico: " + nuevo.getCodigo();
    }
    // RF1. Mecanicos - boton "Ver estado"
    public String verEstado() {
        
        if(mecanicos.isEmpty()){
            return "No hay mecanicos";
        }
        
        String mensaje = "---MECANICOS---";
        
        for(Mecanico m: mecanicos){
            mensaje = mensaje + m.getCodigo() + " Nombre: " + m.getNombre() + "Especialidad: " + m.getEspecialidad() + " Nivel: " + m.getNivel() + " Estado: " + m.getEstado() +" Ordenes: " + m.getMaxOrdenes() + "Lista de Ordenes: " + m.getOrdenes() + "\n";    
        }
        
        mensaje = mensaje + "---ORDENES---";
        if(ordenes.isEmpty()){
            mensaje = mensaje + "No hay ordenes";
        }
        else {
            for(Orden o: ordenes){
                mensaje = mensaje + o.getConsecutivo() + " Placa: " + o.getPlaca() +  "Cliente: " + o.getCliente() + "Especialidad: " + o.getEspecialidad() + "Mecanico: " + o.getMecanico().getCodigo() + "Estado: " + o.getEstado() + "\n";
            }
        }
        return "verEstado: " + mensaje;
    }
    // RF2. Registrar orden - boton "Registrar orden"
    
    //METODOS PRIVADOS
    
    private Orden buscarOrdenVigente(String placa){
        for(Orden o: ordenes){
            boolean esVigente = o.getEstado().equalsIgnoreCase("ASIGNADA") ||o.getEstado().equalsIgnoreCase("REASIGNADA");
            if(esVigente && o.getPlaca().equalsIgnoreCase(placa)){
                return o;
            }
        }
        return null;
    }
    
   private Mecanico buscarConMenosOrdenes(int menosOrdenes){
        Mecanico mejor = null;
        for(Mecanico m: mecanicos){
            if(m.getMaxOrdenes()>= m.getOrdenes()){
                if (mejor == null || m.getOrdenes() < mejor.getMaxOrdenes()){
                    mejor = m;
                }
            }
            return mejor;
        }
        
    }
 
    
    
    public String registrarOrden(String placa, String cliente, int cilindraje, String especialidad) {
        
        if(placa == null || placa.isEmpty() || cliente == null || cliente.isEmpty()){
            return "ERROR: la placa y el cliente son obligatorios";
        }
        
        if(cilindraje <= 50 || cilindraje >= 1500){
            return "ERROR: el cilindraje va de 50 a 1500";
        }
        
        Orden vigente =buscarOrdenVigente(placa);
        if(vigente != null){
            return "ERROR: no hay una orden vigente";
        }
        
        Mecanico eledigo = buscarConMenosOrdenes(cilindraje);
        
        if( elegido == null ){
            return "ERROR: no hay un mecanico elegido";
        }
                
         Orden nuevo = new Orden(cilindraje, placa, cliente, cilindraje, especialidad, eledigo, placa);
         consecutivo ++;
         elegido.setEstado("ASIGNADA");
         
         ordenes.add(nuevo);
        

        return "registrarOrden: sin implementar";
    }
    // RF3. Incapacidad de mecanico - boton "Registrar incapacidad"
    public String incapacitarMecanico(String codigo) {
        
        if(codigo == null || codigo.isEmpty()){
            return "ERROR: el codigo es obligatorio";
        }
        
        if(codigo != null){
            return "ERROR: el codigo ya existe";
        }
        
        if(!codigo.equalsIgnoreCase("DISPONIBLE")){
            return "ERROR: el codigo no esta dispnible ";
        }
        return "incapacitarMecanico: sin implementar";
    }
}
