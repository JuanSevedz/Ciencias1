import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        GestorEmpresas gestor = new GestorEmpresas();
        Scanner scanner = new Scanner(System.in);
        
        // Cargar datos iniciales de la tabla
        cargarDatosIniciales(gestor);
        
        int opcion;
        do {
            mostrarMenu();
            opcion = scanner.nextInt();
            scanner.nextLine(); // Limpiar buffer
            
            switch (opcion) {
                case 1:
                    if (gestor.estaLlena()) {
                        System.out.println("No se pueden agregar más empresas.");
                        break;
                    }
                    
                    System.out.print("Nombre de la empresa: ");
                    String nombre = scanner.nextLine();
                    System.out.print("Fecha de creación (dd/mm/yyyy): ");
                    String fecha = scanner.nextLine();
                    System.out.print("Ventas del mes: ");
                    double ventas = scanner.nextDouble();
                    System.out.print("Número de clientes: ");
                    int clientes = scanner.nextInt();
                    scanner.nextLine(); // Limpiar buffer
                    
                    if (gestor.agregarEmpresa(nombre, fecha, ventas, clientes)) {
                        System.out.println("Empresa agregada exitosamente!");
                    }
                    break;
                    
                case 2:
                    System.out.print("Criterio (nombre/fecha/ventas/clientes): ");
                    String criterio = scanner.nextLine();
                    System.out.print("Orden (ascendente/descendente): ");
                    String orden = scanner.nextLine();
                    
                    gestor.ordenarPorBurbuja(criterio, orden);
                    gestor.mostrarEmpresas();
                    break;
                    
                case 3:
                    System.out.print("Criterio (nombre/fecha/ventas/clientes): ");
                    criterio = scanner.nextLine();
                    System.out.print("Orden (ascendente/descendente): ");
                    orden = scanner.nextLine();
                    
                    gestor.ordenarPorSeleccion(criterio, orden);
                    gestor.mostrarEmpresas();
                    break;
                    
                case 4:
                    System.out.print("Criterio (nombre/fecha/ventas/clientes): ");
                    criterio = scanner.nextLine();
                    System.out.print("Orden (ascendente/descendente): ");
                    orden = scanner.nextLine();
                    
                    gestor.ordenarPorInsercion(criterio, orden);
                    gestor.mostrarEmpresas();
                    break;
                    
                case 5:
                    gestor.mostrarEmpresas();
                    break;
                    
                case 0:
                    System.out.println("¡Hasta luego!");
                    break;
                    
                default:
                    System.out.println("Opción inválida");
            }
        } while (opcion != 0);
        
        scanner.close();
    }
    
    public static void cargarDatosIniciales(GestorEmpresas gestor) {
        // Datos de la tabla original
        gestor.agregarEmpresa("Textiles Luis", "20/03/2008", 37456000.0, 342);
        gestor.agregarEmpresa("Comidas Rápidas: ¡Qué Altas!", "25/12/2018", 62876000.0, 2347);
        gestor.agregarEmpresa("Panadería DKCH", "14/04/2015", 123345000.0, 5654);
        gestor.agregarEmpresa("Zapatería Donde Mercedes", "17/03/2000", 12500000.0, 398);
        gestor.agregarEmpresa("Supermercado San Juan", "10/06/1999", 92889000.0, 2654);
        
        System.out.println("✓ Se han cargado 5 empresas iniciales de la base de datos.");
    }
    
    public static void mostrarMenu() {
        System.out.println("\n=== GESTIÓN DE EMPRESAS ===");
        System.out.println("1. Agregar empresa");
        System.out.println("2. Ordenar por Burbuja");
        System.out.println("3. Ordenar por Selección");
        System.out.println("4. Ordenar por Inserción");
        System.out.println("5. Mostrar empresas");
        System.out.println("0. Salir");
        System.out.print("Seleccione una opción: ");
    }
    
}