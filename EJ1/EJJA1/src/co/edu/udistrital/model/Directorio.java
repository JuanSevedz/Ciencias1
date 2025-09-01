package co.edu.udistrital.model;

public class Directorio {

	private Persona listaContactos[];
	private int tamanio;
	private int ocupados;

	public Directorio() {
		this.tamanio = 30;
		this.ocupados = 0;
		listaContactos = new Persona[tamanio];
	}

	public boolean addPersona(Persona x) {
		if (ocupados < tamanio) {
			listaContactos[ocupados] = x;
			ocupados++;
			return true;
		}
		return false;
	}

	public String verListaContactos() {
		String acum = "";
		for (int i = 0; i < ocupados; i++) {
			acum += listaContactos[i] + "\n";
		}
		return acum;
	}

	// Buscar persona por nombre
	public Persona buscarPersona(String nombre) {
		for (int i = 0; i < ocupados; i++) {
			if (listaContactos[i].getNombre().equalsIgnoreCase(nombre)) {
				return listaContactos[i];
			}
		}
		return null;
	}

	// Eliminar persona por nombre
	public boolean eliminarPersona(String nombre) {
		for (int i = 0; i < ocupados; i++) {
			if (listaContactos[i].getNombre().equalsIgnoreCase(nombre)) {
				for (int j = i; j < ocupados - 1; j++) {
					listaContactos[j] = listaContactos[j + 1];
				}
				listaContactos[ocupados - 1] = null;
				ocupados--;
				return true;
			}
		}
		return false;
	}

}
