public class GestorEmpresas {
    private Object[][] empresas;
    private int contador;
    private final int CAPACIDAD_MAXIMA = 50;
    
    public GestorEmpresas() {
        empresas = new Object[CAPACIDAD_MAXIMA][4];
        // Columna 0: nombre(String), Columna 1: fecha(String), 
        // Columna 2: ventas(Double), Columna 3: clientes(Integer)
        contador = 0;
    }
    
    public boolean agregarEmpresa(String nombre, String fecha, double ventas, int clientes) {
        if (estaLlena()) {
            System.out.println("No se pueden agregar más empresas. Capacidad máxima alcanzada.");
            return false;
        }
        
        empresas[contador][0] = nombre;
        empresas[contador][1] = fecha;
        empresas[contador][2] = ventas;
        empresas[contador][3] = clientes;
        contador++;
        return true;
    }
    
    public boolean estaLlena() {
        return contador >= CAPACIDAD_MAXIMA;
    }
    
    public boolean estaVacia() {
        return contador == 0;
    }
    
    // Algoritmo Burbuja
    public void ordenarPorBurbuja(String criterio, String orden) {
        if (estaVacia()) {
            System.out.println("No hay empresas para ordenar.");
            return;
        }
        
        for (int i = 0; i < contador - 1; i++) {
            for (int j = 0; j < contador - i - 1; j++) {
                boolean intercambiar = false;
                
                switch (criterio.toLowerCase()) {
                    case "nombre":
                        String nombre1 = (String) empresas[j][0];
                        String nombre2 = (String) empresas[j + 1][0];
                        if (orden.equalsIgnoreCase("ascendente")) {
                            intercambiar = nombre1.compareTo(nombre2) > 0;
                        } else {
                            intercambiar = nombre1.compareTo(nombre2) < 0;
                        }
                        break;
                    case "fecha":
                        String fecha1 = (String) empresas[j][1];
                        String fecha2 = (String) empresas[j + 1][1];
                        if (orden.equalsIgnoreCase("ascendente")) {
                            intercambiar = fecha1.compareTo(fecha2) > 0;
                        } else {
                            intercambiar = fecha1.compareTo(fecha2) < 0;
                        }
                        break;
                    case "ventas":
                        Double ventas1 = (Double) empresas[j][2];
                        Double ventas2 = (Double) empresas[j + 1][2];
                        if (orden.equalsIgnoreCase("ascendente")) {
                            intercambiar = ventas1 > ventas2;
                        } else {
                            intercambiar = ventas1 < ventas2;
                        }
                        break;
                    case "clientes":
                        Integer clientes1 = (Integer) empresas[j][3];
                        Integer clientes2 = (Integer) empresas[j + 1][3];
                        if (orden.equalsIgnoreCase("ascendente")) {
                            intercambiar = clientes1 > clientes2;
                        } else {
                            intercambiar = clientes1 < clientes2;
                        }
                        break;
                }
                
                if (intercambiar) {
                    intercambiarFilas(j, j + 1);
                }
            }
        }
    }
    
    // Algoritmo Selección
    public void ordenarPorSeleccion(String criterio, String orden) {
        if (estaVacia()) {
            System.out.println("No hay empresas para ordenar.");
            return;
        }
        
        for (int i = 0; i < contador - 1; i++) {
            int indiceMinMax = i;
            for (int j = i + 1; j < contador; j++) {
                boolean esMinMax = false;
                
                switch (criterio.toLowerCase()) {
                    case "nombre":
                        String nombre1 = (String) empresas[j][0];
                        String nombre2 = (String) empresas[indiceMinMax][0];
                        if (orden.equalsIgnoreCase("ascendente")) {
                            esMinMax = nombre1.compareTo(nombre2) < 0;
                        } else {
                            esMinMax = nombre1.compareTo(nombre2) > 0;
                        }
                        break;
                    case "fecha":
                        String fecha1 = (String) empresas[j][1];
                        String fecha2 = (String) empresas[indiceMinMax][1];
                        if (orden.equalsIgnoreCase("ascendente")) {
                            esMinMax = fecha1.compareTo(fecha2) < 0;
                        } else {
                            esMinMax = fecha1.compareTo(fecha2) > 0;
                        }
                        break;
                    case "ventas":
                        Double ventas1 = (Double) empresas[j][2];
                        Double ventas2 = (Double) empresas[indiceMinMax][2];
                        if (orden.equalsIgnoreCase("ascendente")) {
                            esMinMax = ventas1 < ventas2;
                        } else {
                            esMinMax = ventas1 > ventas2;
                        }
                        break;
                    case "clientes":
                        Integer clientes1 = (Integer) empresas[j][3];
                        Integer clientes2 = (Integer) empresas[indiceMinMax][3];
                        if (orden.equalsIgnoreCase("ascendente")) {
                            esMinMax = clientes1 < clientes2;
                        } else {
                            esMinMax = clientes1 > clientes2;
                        }
                        break;
                }
                
                if (esMinMax) {
                    indiceMinMax = j;
                }
            }
            intercambiarFilas(i, indiceMinMax);
        }
    }
    
    // Algoritmo Inserción
    public void ordenarPorInsercion(String criterio, String orden) {
        if (estaVacia()) {
            System.out.println("No hay empresas para ordenar.");
            return;
        }
        
        for (int i = 1; i < contador; i++) {
            Object[] clave = new Object[4];
            // Copiar fila completa
            clave[0] = empresas[i][0];
            clave[1] = empresas[i][1];
            clave[2] = empresas[i][2];
            clave[3] = empresas[i][3];
            
            int j = i - 1;
            
            while (j >= 0) {
                boolean mover = false;
                
                switch (criterio.toLowerCase()) {
                    case "nombre":
                        String nombre1 = (String) empresas[j][0];
                        String nombre2 = (String) clave[0];
                        if (orden.equalsIgnoreCase("ascendente")) {
                            mover = nombre1.compareTo(nombre2) > 0;
                        } else {
                            mover = nombre1.compareTo(nombre2) < 0;
                        }
                        break;
                    case "fecha":
                        String fecha1 = (String) empresas[j][1];
                        String fecha2 = (String) clave[1];
                        if (orden.equalsIgnoreCase("ascendente")) {
                            mover = fecha1.compareTo(fecha2) > 0;
                        } else {
                            mover = fecha1.compareTo(fecha2) < 0;
                        }
                        break;
                    case "ventas":
                        Double ventas1 = (Double) empresas[j][2];
                        Double ventas2 = (Double) clave[2];
                        if (orden.equalsIgnoreCase("ascendente")) {
                            mover = ventas1 > ventas2;
                        } else {
                            mover = ventas1 < ventas2;
                        }
                        break;
                    case "clientes":
                        Integer clientes1 = (Integer) empresas[j][3];
                        Integer clientes2 = (Integer) clave[3];
                        if (orden.equalsIgnoreCase("ascendente")) {
                            mover = clientes1 > clientes2;
                        } else {
                            mover = clientes1 < clientes2;
                        }
                        break;
                }
                
                if (!mover) break;
                
                // Mover fila hacia adelante
                empresas[j + 1][0] = empresas[j][0];
                empresas[j + 1][1] = empresas[j][1];
                empresas[j + 1][2] = empresas[j][2];
                empresas[j + 1][3] = empresas[j][3];
                j--;
            }
            
            // Insertar la clave en su posición correcta
            empresas[j + 1][0] = clave[0];
            empresas[j + 1][1] = clave[1];
            empresas[j + 1][2] = clave[2];
            empresas[j + 1][3] = clave[3];
        }
    }
    
    private void intercambiarFilas(int fila1, int fila2) {
        for (int col = 0; col < 4; col++) {
            Object temp = empresas[fila1][col];
            empresas[fila1][col] = empresas[fila2][col];
            empresas[fila2][col] = temp;
        }
    }
    
    public void mostrarEmpresas() {
        if (estaVacia()) {
            System.out.println("No hay empresas registradas.");
            return;
        }
        
        System.out.println("\n" + "=".repeat(70));
        System.out.printf("%-25s %-15s %12s %8s%n", 
                         "Nombre", "Fecha Creación", "Ventas Mes", "Clientes");
        System.out.println("-".repeat(70));
        
        for (int i = 0; i < contador; i++) {
            System.out.printf("%-25s %-15s %12.0f %8d%n", 
                            empresas[i][0], empresas[i][1], 
                            empresas[i][2], empresas[i][3]);
        }
        System.out.println("=".repeat(70));
    }
}