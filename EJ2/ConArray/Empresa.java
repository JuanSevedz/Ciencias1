public class Empresa {
    private String nombre;
    private String fechaCreacion;
    private double ventasMes;
    private int numClientes;

    public Empresa(String nombre, String fechaCreacion, double ventasMes, int numClientes) {
        this.nombre = nombre;
        this.fechaCreacion = fechaCreacion;
        this.ventasMes = ventasMes;
        this.numClientes = numClientes;
    }

    public String getNombre() {
        return nombre;
    }

    public String getFechaCreacion() {
        return fechaCreacion;
    }

    public double getVentasMes() {
        return ventasMes;
    }

    public int getNumClientes() {
        return numClientes;
    }

    @Override
    public String toString() {
        return String.format("%-25s %-12s %-12.2f %-6d",
                nombre, fechaCreacion, ventasMes, numClientes);
    }
}
