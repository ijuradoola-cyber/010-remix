package model;

/**
 * Representa una consulta con sus características. Permite mostrar datos.
 * 
 * @author Iker
 * @version 1.0
 * @since 15-05-2026
 *
 */
public class Consulta {

	private String codConsulta;
	private String idioma;
	private String fecha;
	private String dniUsuario;
	private String codTema;
	private String nomTema;
	private String departamento;

	// CONSTRUCTORES
	/**
	 * Constructor por defecto
	 */
	public Consulta() {

	}

	/**
	 * Constructor parametrizado
	 * 
	 * @param codConsulta  Código de la consulta (1 letra + 9 números)
	 * @param idioma       Idioma de la consulta
	 * @param fecha        Fecha de la consulta
	 * @param dniUsuario   DNI del usuario que hizo la consulta
	 * @param codTema      Código del tema de la consulta (1 letra + 9 números)
	 * @param nomTema      Nombre del tema de la consulta
	 * @param departamento Departamento del tema de la consulta (Tramiteak, Sailak o
	 *                     Informazioa)
	 */
	public Consulta(String codConsulta, String idioma, String fecha, String dniUsuario, String codTema, String nomTema,
			String departamento) {

		this.codConsulta = codConsulta;
		this.idioma = idioma;
		this.fecha = fecha;
		this.dniUsuario = dniUsuario;
		this.codTema = codTema;
		this.nomTema = nomTema;
		this.departamento = departamento;

	}

	// GETTERS Y SETTERS

	/**
	 * 
	 * @return el código de la consulta (1 letra + 9 números)
	 */
	public String getCodConsulta() {
		return codConsulta;
	}

	/**
	 * 
	 * @param codConsulta el código de la consulta a asignar (1 letra + 9 números)
	 */
	public void setCodConsulta(String codConsulta) {
		this.codConsulta = codConsulta;
	}

	/**
	 * 
	 * @return el idioma
	 */
	public String getIdioma() {
		return idioma;
	}

	/**
	 * 
	 * @param idioma el idioma a asignar
	 */
	public void setIdioma(String idioma) {
		this.idioma = idioma;
	}

	/**
	 * 
	 * @return la fecha
	 */
	public String getFecha() {
		return fecha;
	}

	/**
	 * 
	 * @param fecha la fecha a asignar
	 */
	public void setFecha(String fecha) {
		this.fecha = fecha;
	}

	/**
	 * 
	 * @return el DNI del usuario que hizo la consulta
	 */
	public String getDniUsuario() {
		return dniUsuario;
	}

	/**
	 * 
	 * @param dniUsuario el DNI del usuario que hizo la consulta a asignar
	 */
	public void setDniUsuario(String dniUsuario) {
		this.dniUsuario = dniUsuario;
	}

	/**
	 * 
	 * @return el código del tema de la consulta (1 letra + 9 números)
	 */
	public String getCodTema() {
		return codTema;
	}

	/**
	 * 
	 * @param codTema el código del tema de la consulta a asignar (1 letra + 9
	 *                números)
	 */
	public void setCodTema(String codTema) {
		this.codTema = codTema;
	}

	/**
	 * 
	 * @return nombre del tema de la consulta
	 */
	public String getNomTema() {
		return nomTema;
	}

	/**
	 * 
	 * @param nomTema el nombre del tema de la consulta a asignar
	 */
	public void setNomTema(String nomTema) {
		this.nomTema = nomTema;
	}

	/**
	 * 
	 * @return departamento del tema de la consulta (Tramiteak, Sailak o
	 *         Informazioa)
	 */
	public String getDepartamento() {
		return departamento;
	}

	/**
	 * 
	 * @param departamento el departamento del tema de la consulta a asignar
	 *                     (Tramiteak, Sailak o Informazioa)
	 */
	public void setDepartamento(String departamento) {
		this.departamento = departamento;
	}

	// toString

	/**
	 * Devuelve los datos principales de Consulta para la vista del administrador.
	 * 
	 * @return Los datos principales de Consulta.
	 */
	@Override
	public String toString() {
		return "Consulta [codConsulta=" + codConsulta + ", idioma=" + idioma + ", fecha=" + fecha + ", dniUsuario="
				+ dniUsuario + ", codTema=" + codTema + ", nomTema=" + nomTema + ", departamento=" + departamento + "]";
	}

	/**
	 * Devuelve algunos de los datos de Consulta para la vista del trabajador.
	 * 
	 * @return Los datos principales de la Consulta, pero sin los códigos y el DNI
	 *         del usuario.
	 */
	public String vistaTrabajador() {

		return "Consulta [idioma=" + idioma + ", fecha=" + fecha + ", nomTema=" + nomTema + ", departamento="
				+ departamento + "]";

	}

}
