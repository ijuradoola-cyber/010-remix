package model;

public class Tema {

	private String codTema;
	private String nombre;
	private String tipo;

	// CONSTRUCTORES

	public Tema() {

	}

	public Tema(String codTema, String nombre, String tipo) {

		this.codTema = codTema;
		this.nombre = nombre;
		this.tipo = tipo;

	}

	// GETTERS Y SETTERS

	public String getCodTema() {
		return codTema;
	}

	public void setCodTema(String codTema) {
		this.codTema = codTema;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	// toString

	@Override
	public String toString() {
		return "Tema [codTema=" + codTema + ", nombre=" + nombre + ", tipo=" + tipo + "]";
	}

}
