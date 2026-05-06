package model;

public class Administrador extends Usuario {

	// CONSTRUCTORES

	public Administrador() {
		super();

	}

	public Administrador(String dni, String nombre, String apellidos, String contrasena, String username,
			String direccion, String telefono, String correo, int rol) {
		super(dni, nombre, apellidos, contrasena, username, direccion, telefono, correo, rol);

	}

}
