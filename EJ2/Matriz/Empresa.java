public class Empresa {
    private String nombre;
    private String fechaCreacion;
    private double ventasDelMes;
    private int numeroDeClientes;
    
    public Empresa(String nombre, String fechaCreacion, 
                   double ventasDelMes, int numeroDeClientes) {
        this.nombre = nombre;
        this.fechaCreacion = fechaCreacion;
        this.ventasDelMes = ventasDelMes;
        this.numeroDeClientes = numeroDeClientes;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public String getFechaCreacion() {
        return fechaCreacion;
    }
    
    public double getVentasDelMes() {
        return ventasDelMes;
    }
    
    public int getNumeroDeClientes() {
        return numeroDeClientes;
    }
    
    @Override
    public String toString() {
        return String.format("%-25s %-15s %12.3f %8d", 
                           nombre, fechaCreacion, ventasDelMes, numeroDeClientes);
    }
}