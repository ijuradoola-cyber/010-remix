package model;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;

/**
 * Representa un tema con sus características. Permite mostrar datos.
 * 
 * @author Iker
 * @version 1.0
 * @since 15-05-2026
 *
 */
public class Tema {

	@JacksonXmlProperty(localName = "codTema")
	private String codTema;
	@JacksonXmlProperty(localName = "tramBs")
	private String nombre;
	@JacksonXmlProperty(localName = "gaia")
	private String tipo;

	// CONSTRUCTORES
	/**
	 * Constructor por defecto
	 */
	public Tema() {

	}

	/**
	 * Constructor parametrizado
	 * 
	 * @param codTema Código del tema (1 letra + 9 números)
	 * @param nombre  Nombre del tema
	 * @param tipo    Tipo del tema (Tramiteak, Sailak o Informazioa)
	 */
	public Tema(String codTema, String nombre, String tipo) {

		this.codTema = codTema;
		this.nombre = nombre;
		this.tipo = tipo;

	}

	// GETTERS Y SETTERS
	/**
	 * 
	 * @return el código (1 letra + 9 números)
	 */
	public String getCodTema() {
		return codTema;
	}

	/**
	 * 
	 * @param codTema el código a asignar (1 letra + 9 números)
	 */
	public void setCodTema(String codTema) {
		this.codTema = codTema;
	}

	/**
	 * 
	 * @return el nombre
	 */
	public String getNombre() {
		return nombre;
	}

	/**
	 * 
	 * @param nombre el nombre a asignar
	 */
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	/**
	 * 
	 * @return el tipo (Tramiteak, Sailak o Informazioa)
	 */
	public String getTipo() {
		return tipo;
	}

	/**
	 * 
	 * @param tipo el tipo a asignar (Tramiteak, Sailak o Informazioa)
	 */
	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	// toString
	/**
	 * Devuelve los datos principales del Tema.
	 * 
	 * @return Los datos principales del Tema.
	 */

	@Override
	public String toString() {
		return "Tema [codTema=" + codTema + ", nombre=" + nombre + ", tipo=" + tipo + "]";
	}

}
