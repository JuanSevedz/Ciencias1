import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Empresa[] datos = {
            new Empresa("Textiles LuisP", "20/03/2008", 37456.000, 342),
            new Empresa("Comidas Rápidas: ¡Qué Alitas!", "25/12/2018", 62876.000, 2347),
            new Empresa("Panadería DKCH", "14/04/2015", 123345.000, 5654),
            new Empresa("Zapatería Donde Mercedes", "17/03/2000", 12500.000, 398),
            new Empresa("Supermercado San Juan", "10/06/1999", 92889.000, 2654)
        };

        GestorEmpresas gestor = new GestorEmpresas(datos);

        System.out.println("Seleccione algoritmo de ordenamiento: ");
        System.out.println("1. Burbuja\n2. Selección\n3. Inserción");
        int algoritmo = sc.nextInt();

        System.out.println("Seleccione atributo a ordenar: ");
        System.out.println("1. Nombre\n2. Fecha de Creación\n3. Ventas del Mes\n4. Número de Clientes");
        int atributo = sc.nextInt();

        System.out.println("Seleccione orden: ");
        System.out.println("1. Ascendente\n2. Descendente");
        int orden = sc.nextInt();

        switch (algoritmo) {
            case 1: gestor.ordenarBurbuja(atributo, orden); break;
            case 2: gestor.ordenarSeleccion(atributo, orden); break;
            case 3: gestor.ordenarInsercion(atributo, orden); break;
            default: System.out.println("Opción inválida");
        }

        System.out.println("\nResultado ordenado:\n");
        gestor.mostrarEmpresas();

        sc.close();
    }
}
