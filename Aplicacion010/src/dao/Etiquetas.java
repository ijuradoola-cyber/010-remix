package dao;

public final class Etiquetas {

	private Etiquetas() {
	}

	public static String idioma(String valor) {
		return "Espanol".equalsIgnoreCase(valor) ? "Gaztelera" : valor;
	}

	public static String gaia(String tipo) {
		if ("Tramiteak".equals(tipo)) {
			return "Tramitea";
		}
		if ("Sailak".equals(tipo)) {
			return "Beste Saila";
		}
		return tipo;
	}

	public static String fecha(String valor) {
		return valor != null && valor.length() >= 16 ? valor.substring(0, 16) : valor;
	}
}