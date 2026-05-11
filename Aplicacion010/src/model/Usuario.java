package model;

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

	public Usuario() {

	}

	public Usuario(String dni, String nombre, String apellidos, String contrasena, String username, String direccion,
			String telefono, String correo, int rol) {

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
	
	public String getDni() {
		return dni;
	}

	public void setDni(String dni) {
		this.dni = dni;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApellidos() {
		return apellidos;
	}

	public void setApellidos(String apellidos) {
		this.apellidos = apellidos;
	}

	public String getContrasena() {
		return contrasena;
	}

	public void setContrasena(String contrasena) {
		this.contrasena = contrasena;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getDireccion() {
		return direccion;
	}

	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}

	public String getTelefono() {
		return telefono;
	}

	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}

	public String getCorreo() {
		return correo;
	}

	public void setCorreo(String correo) {
		this.correo = correo;
	}

	public int getRol() {
		return rol;
	}

	public void setRol(int rol) {
		this.rol = rol;
	}

	// toString
	
	@Override
	public String toString() {
		return "Usuario [dni=" + dni + ", nombre=" + nombre + ", apellidos=" + apellidos + ", contrasena=" + contrasena
				+ ", username=" + username + ", direccion=" + direccion + ", telefono=" + telefono + ", correo="
				+ correo + ", rol=" + rol + "]";
	}
	
}
