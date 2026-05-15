package model;

/**
 * Representa un usuario del sistema con sus características básicas. Permite
 * mostrar datos.
 * 
 * @author Iker
 * @version 1.0
 * @since 15-05-2026
 *
 */
public class Usuario {

	private String dni;
	private String nombre;
	private String apellidos;
	private String contrasena;
	private String username;
	private String direccion;
	private String telefono;
	private String correo;
	private int rol; // 0 Administrador - 1 Trabajador

	// CONSTRUCTORES
	/**
	 * Constructor por defecto
	 */
	public Usuario() {

	}

	/**
	 * Constructor parametrizado
	 * 
	 * @param dni        DNI del usuario (8 números + 1 letra)
	 * @param nombre     Nombre del usuario
	 * @param apellidos  Apellidos del usuario
	 * @param username   Username del usuario
	 * @param contrasena Contraseña del usuario
	 * @param telefono   Telefono del usuario
	 * @param direccion  Direccion del usuario
	 * @param correo     Correo del usuario
	 * @param rol        Rol del usuario (0 Administrador - 1 Trabajador)
	 */
	public Usuario(String dni, String nombre, String apellidos, String username, String contrasena, String telefono,
			String direccion, String correo, int rol) {

		this.dni = dni;
		this.nombre = nombre;
		this.apellidos = apellidos;
		this.contrasena = contrasena;
		this.username = username;
		this.direccion = direccion;
		this.telefono = telefono;
		this.correo = correo;
		this.rol = rol;

	}

	// GETTERS Y SETTERS

	/**
	 * 
	 * @return el DNI del usuario (8 números + 1 letra)
	 */
	public String getDni() {
		return dni;
	}

	/**
	 * 
	 * @param dni el DNI (8 números + 1 letra) a asignar
	 */
	public void setDni(String dni) {
		this.dni = dni;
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
	 * @return los apellidos
	 */
	public String getApellidos() {
		return apellidos;
	}

	/**
	 * 
	 * @param apellidos los apellidos a asignar
	 */
	public void setApellidos(String apellidos) {
		this.apellidos = apellidos;
	}

	/**
	 * 
	 * @return la contraseña
	 */
	public String getContrasena() {
		return contrasena;
	}

	/**
	 * 
	 * @param contrasena la contraseña a asignar
	 */
	public void setContrasena(String contrasena) {
		this.contrasena = contrasena;
	}

	/**
	 * 
	 * @return el nombre de usuario
	 */
	public String getUsername() {
		return username;
	}

	/**
	 * 
	 * @param username el nombre de usuario a asignar
	 */
	public void setUsername(String username) {
		this.username = username;
	}

	/**
	 * 
	 * @return la direccion
	 */
	public String getDireccion() {
		return direccion;
	}

	/**
	 * 
	 * @param direccion la direccion a asignar
	 */
	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}

	/**
	 * 
	 * @return el telefono
	 */
	public String getTelefono() {
		return telefono;
	}

	/**
	 * 
	 * @param telefono el telefono a asignar
	 */
	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}

	/**
	 * 
	 * @return el correo
	 */
	public String getCorreo() {
		return correo;
	}

	/**
	 * 
	 * @param correo el correo a asignar
	 */
	public void setCorreo(String correo) {
		this.correo = correo;
	}

	/**
	 * 
	 * @return el rol (0 Administrador - 1 Trabajador)
	 */
	public int getRol() {
		return rol;
	}

	/**
	 * 
	 * @param rol el rol a asignar (0 Administrador - 1 Trabajador)
	 */
	public void setRol(int rol) {
		this.rol = rol;
	}

	// toString
	/**
	 * Devuelve los datos principales del usuario
	 * 
	 * @return Los datos principales del usuario
	 */
	@Override
	public String toString() {
		return "Usuario [dni=" + dni + ", nombre=" + nombre + ", apellidos=" + apellidos + ", contrasena=" + contrasena
				+ ", username=" + username + ", direccion=" + direccion + ", telefono=" + telefono + ", correo="
				+ correo + ", rol=" + rol + "]";
	}

}
