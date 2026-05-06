package model;

public class Consulta {

	private String codConsulta;
	private String idioma;
	private String fecha;
	private String dniUsuario;
	private String codTema;

	// CONSTRUCTORES

	public Consulta() {

	}

	public Consulta(String codConsulta, String idioma, String fecha, String dniUsuario, String codTema) {

		this.codConsulta = codConsulta;
		this.idioma = idioma;
		this.fecha = fecha;
		this.dniUsuario = dniUsuario;
		this.codTema = codTema;

	}

	// GETTERS Y SETTERS

	public String getCodConsulta() {
		return codConsulta;
	}

	public void setCodConsulta(String codConsulta) {
		this.codConsulta = codConsulta;
	}

	public String getIdioma() {
		return idioma;
	}

	public void setIdioma(String idioma) {
		this.idioma = idioma;
	}

	public String getFecha() {
		return fecha;
	}

	public void setFecha(String fecha) {
		this.fecha = fecha;
	}

	public String getDniUsuario() {
		return dniUsuario;
	}

	public void setDniUsuario(String dniUsuario) {
		this.dniUsuario = dniUsuario;
	}

	public String getCodTema() {
		return codTema;
	}

	public void setCodTema(String codTema) {
		this.codTema = codTema;
	}

	// toString

	@Override
	public String toString() {
		return "Consulta [codConsulta=" + codConsulta + ", idioma=" + idioma + ", fecha=" + fecha + ", dniUsuario="
				+ dniUsuario + ", codTema=" + codTema + "]";
	}

}
