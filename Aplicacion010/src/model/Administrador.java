package model;

/**
 * Representa un administrador del ayuntamiento con sus características básicas.
 * Extiende el uso de la clase {@code Usuario}.
 * 
 * @author Iker
 * @version 1.0
 * @since 15-05-2026
 *
 */
public class Administrador extends Usuario {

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
	 * @param dni        DNI del administrador (8 números + 1 letra)
	 * @param nombre     Nombre del administrador
	 * @param apellidos  Apellidos del administrador
	 * @param contrasena Contraseña del administrador
	 * @param username   Username del administrador
	 * @param direccion  Direccion del administrador
	 * @param telefono   Telefono del administrador
	 * @param correo     Correo del administrador
	 * @param rol        Rol del administrador (0 Administrador - 1 Trabajador)
	 */
	public Administrador(String dni, String nombre, String apellidos, String contrasena, String username,
			String direccion, String telefono, String correo, int rol) {
		super(dni, nombre, apellidos, contrasena, username, direccion, telefono, correo, rol);

	}

	@Override
	public String toString() {
		return "Administrador [dni=" + getDni() + ", nombre=" + getNombre() + ", apellidos=" + getApellidos()
				+ ", contrasena=" + getContrasena() + ", username=" + getUsername() + ", direccion=" + getDireccion()
				+ ", telefono=" + getTelefono() + ", correo=" + getCorreo() + ", rol=" + getRol() + "]";
	}

}
