package model;

public class Consulta {

	private String codConsulta;
	private String idioma;
	private String fecha;
	private String dniUsuario;
	private String codTema;
	private String nomTema;
	private String departamento;

	// CONSTRUCTORES

	public Consulta() {

	}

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

	public String getNomTema() {
		return nomTema;
	}

	public void setNomTema(String nomTema) {
		this.nomTema = nomTema;
	}

	public String getDepartamento() {
		return departamento;
	}

	public void setDepartamento(String departamento) {
		this.departamento = departamento;
	}

	// toString

	@Override
	public String toString() {
		return "Consulta [codConsulta=" + codConsulta + ", idioma=" + idioma + ", fecha=" + fecha + ", dniUsuario="
				+ dniUsuario + ", codTema=" + codTema + ", nomTema=" + nomTema + ", departamento=" + departamento + "]";
	}
	
	public String vistaTrabajador() {
		
		return "Consulta [idioma=" + idioma + ", fecha=" + fecha + ", nomTema=" + nomTema + ", departamento=" + departamento + "]";
		
	}

}
