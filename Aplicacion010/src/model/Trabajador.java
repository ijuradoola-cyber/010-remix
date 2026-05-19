package model;

/**
 * Representa un trabajador del ayuntamiento con sus características básicas.
 * Extiende el uso de la clase {@code Usuario}.
 * 
 * @author Iker
 * @version 1.0
 * @since 15-05-2026
 *
 */
public class Trabajador extends Usuario {

	// CONSTRUCTORES
	/**
	 * Constructor por defecto
	 */
	public Trabajador() {
		super();

	}

	/**
	 * Constructor parametrizado
	 * 
	 * @param dni        DNI del trabajador (8 números + 1 letra)
	 * @param nombre     Nombre del trabajador
	 * @param apellidos  Apellidos del trabajador
	 * @param contrasena Contraseña del trabajador
	 * @param username   Username del trabajador
	 * @param direccion  Direccion del trabajador
	 * @param telefono   Telefono del trabajador
	 * @param correo     Correo del trabajador
	 * @param rol        Rol del trabajador (0 Administrador - 1 Trabajador)
	 */
	public Trabajador(String dni, String nombre, String apellidos, String contrasena, String username, String direccion,
			String telefono, String correo, int rol) {
		super(dni, nombre, apellidos, contrasena, username, direccion, telefono, correo, rol);

	}

	@Override
	public String toString() {
		return "Trabajador [dni=" + getDni() + ", nombre=" + getNombre() + ", apellidos=" + getApellidos()
				+ ", contrasena=" + getContrasena() + ", username=" + getUsername() + ", direccion=" + getDireccion()
				+ ", telefono=" + getTelefono() + ", correo=" + getCorreo() + ", rol=" + getRol() + "]";
	}

}
