package model;

/**
 * Representa un Administrador con sus características. Extiende el uso de la
 * clase {@code Usuario}.
 * 
 * @author Iker
 * @version 1.0
 * @since 15-05-2026
 *
 */
public final class Administrador extends Usuario {

	// CONSTRUCTORES
	/**
	 * Constructor por defecto
	 */
	public Administrador() {
		super();

	}

	/**
	 * Constructor parametrizado
	 * 
	 * @param dni        DNI del Administrador
	 * @param nombre     Nombre del Administrador
	 * @param apellidos  Apellidos del Administrador
	 * @param contrasena Contraseña del Administrador
	 * @param username   Username del Administrador
	 * @param direccion  Direccion del Administrador
	 * @param telefono   Telefono del Administrador
	 * @param correo     Correo del Administrador
	 * @param rol        Rol del Administrador
	 */
	public Administrador(String dni, String nombre, String apellidos, String contrasena, String username,
			String direccion, String telefono, String correo, int rol) {
		super(dni, nombre, apellidos, contrasena, username, direccion, telefono, correo, rol);

	}

}
