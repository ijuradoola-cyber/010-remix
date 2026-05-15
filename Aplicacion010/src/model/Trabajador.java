package model;

public final class Trabajador extends Usuario {

	// CONSTRUCTORES

	public Trabajador() {
		super();

	}

	public Trabajador(String dni, String nombre, String apellidos, String contrasena, String username, String direccion,
			String telefono, String correo, int rol) {
		super(dni, nombre, apellidos, contrasena, username, direccion, telefono, correo, rol);

	}

}
