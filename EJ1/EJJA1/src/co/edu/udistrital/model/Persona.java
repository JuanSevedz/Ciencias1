package co.edu.udistrital.model;

public class Persona {

	private String nombre;
	private int edad;
	private String paisOrigen;
	private String telefono;
	
	public Persona() {
		this.nombre = "";
		this.edad = 0;
		this.paisOrigen = "";
		this.telefono = "";
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public int getEdad() {
		return edad;
	}

	public void setEdad(int edad) {
		this.edad = edad;
	}

	public String getPaisOrigen() {
		return paisOrigen;
	}

	public void setPaisOrigen(String paisOrigen) {
		this.paisOrigen = paisOrigen;
	}

	public String getTelefono() {
		return telefono;
	}

	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}

	@Override
	public String toString() {
		return "Persona [nombre=" + nombre + ", edad=" + edad + ", paisOrigen=" + paisOrigen + ", telefono=" + telefono
				+ "]";
	}	
	
}
