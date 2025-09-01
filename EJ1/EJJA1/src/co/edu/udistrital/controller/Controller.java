package co.edu.udistrital.controller;

import co.edu.udistrital.model.Directorio;
import co.edu.udistrital.model.Persona;
import co.edu.udistrital.view.VistaConsola;

public class Controller {
	
    private VistaConsola vista;
    private Directorio directorio;
	
    public Controller() {
        vista = new VistaConsola();
        directorio = new Directorio();
    }
	
    public void run() {
        int opcion = 0;
		
        do {
            vista.mostrarInformacion("\n=== MENÚ PRINCIPAL ===\n" +
                                     "1. Agregar persona\n" +
                                     "2. Ver lista de contactos\n" +
                                     "3. Buscar persona\n" +
                                     "4. Eliminar persona\n" +
                                     "5. Editar persona\n" +
                                     "6. Salir\n");

            try {
                opcion = Integer.parseInt(vista.leerDato("Seleccione una opción: "));
            } catch (NumberFormatException e) {
                vista.mostrarInformacion("Opción inválida, ingrese un número.");
                continue;
            }

            switch(opcion) {
                case 1:
                    agregarPersona();
                    break;
                case 2:
                    vista.mostrarInformacion(directorio.verListaContactos());
                    break;
                case 3:
                    buscarPersona();
                    break;
                case 4:
                    eliminarPersona();
                    break;
                case 5:
                    editarPersona();
                    break;
                case 6:
                    vista.mostrarInformacion("Saliendo del programa...");
                    break;
                default:
                    vista.mostrarInformacion("Opción no válida, intente de nuevo.");
            }

        } while(opcion != 6);
    }
	
    private void agregarPersona() {
        String n = vista.leerDato("Ingrese nombre de la persona: ");
        int e = Integer.parseInt(vista.leerDato("Ingrese edad de la persona: "));
        String po = vista.leerDato("Ingrese país de origen de la persona: ");
        String t = vista.leerDato("Ingrese número telefónico de la persona: ");
		
        Persona x = new Persona();
        x.setNombre(n);
        x.setEdad(e);
        x.setPaisOrigen(po);
        x.setTelefono(t);
		
        if (directorio.addPersona(x)) {
            vista.mostrarInformacion("Persona agregada con éxito.");
        } else {
            vista.mostrarInformacion("No se pudo agregar, directorio lleno.");
        }
    }

    private void buscarPersona() {
        String nombreBuscar = vista.leerDato("Ingrese el nombre a buscar: ");
        Persona encontrada = directorio.buscarPersona(nombreBuscar);
        if (encontrada != null) {
            vista.mostrarInformacion("Encontrado: " + encontrada);
        } else {
            vista.mostrarInformacion("No se encontró la persona.");
        }
    }

    private void eliminarPersona() {
        String nombreEliminar = vista.leerDato("Ingrese el nombre a eliminar: ");
        if (directorio.eliminarPersona(nombreEliminar)) {
            vista.mostrarInformacion("Persona eliminada con éxito.");
        } else {
            vista.mostrarInformacion("No se encontró la persona.");
        }
    }

    private void editarPersona() {
        String nombreEditar = vista.leerDato("Ingrese el nombre de la persona a editar: ");
        Persona persona = directorio.buscarPersona(nombreEditar);
        if (persona != null) {
            vista.mostrarInformacion("Editando persona: " + persona);
            String n = vista.leerDato("Nuevo nombre (actual: " + persona.getNombre() + "): ");
            int e = Integer.parseInt(vista.leerDato("Nueva edad (actual: " + persona.getEdad() + "): "));
            String po = vista.leerDato("Nuevo país de origen (actual: " + persona.getPaisOrigen() + "): ");
            String t = vista.leerDato("Nuevo teléfono (actual: " + persona.getTelefono() + "): ");

            persona.setNombre(n);
            persona.setEdad(e);
            persona.setPaisOrigen(po);
            persona.setTelefono(t);

            vista.mostrarInformacion("Persona editada con éxito.");
        } else {
            vista.mostrarInformacion("No se encontró la persona.");
        }
    }
}
