package view;

import java.sql.SQLException;
import java.util.Scanner;

import controller.Controller;

public class MainPruebas {

	private static Scanner sc = new Scanner(System.in);
	private static Controller controller = new Controller();

	public static void main(String[] args) throws SQLException {
		// TODO Auto-generated method stub

		int opcionMenu = -1;

		while (opcionMenu != 0) {

			System.out.println("\nMenu prueba:\n");
			System.out.println("[1] Menu administrador");
			System.out.println("[2] Menu trabajador");
			System.out.println("[0] SALIR\n");

			System.out.print("\nElija una opcion: ");
			opcionMenu = Integer.parseInt(sc.nextLine());

			switch (opcionMenu) {

			case 1:

				menuAdministradores();

				break;

			case 2:

				menuTrabajadores();

				break;

			default:

				if (opcionMenu != 0) {

					System.out.println("Opcion no valida, vuelva a intentarlo.");

				} else {

					System.out.println("\n🎵🎵 CHAU CONCHETUMARE 🎵🎵");

				}

			}

		}

	}

	public static void menuAdministradores() throws SQLException {

		int opcionMenu = -1;

		while (opcionMenu != 0) {

			mostrarMenuAdmins();

			System.out.print("Elija una opcion: ");
			opcionMenu = Integer.parseInt(sc.nextLine());

			switch (opcionMenu) {

			case 1:

				System.out.println("Administradores:\n");

				controller.getAdministradores().forEach(admin -> System.out.println(admin));

				System.out.println("\nTrabajadores: \n");

				controller.getTrabajadores().forEach(usu -> System.out.println(usu));

				break;

			case 2:

				String[] datos = new String[9];

				System.out.print("Escriba DNI: ");
				datos[0] = sc.nextLine();

				System.out.print("Escriba nombre: ");
				datos[1] = sc.nextLine();

				System.out.print("Escriba apellidos: ");
				datos[2] = sc.nextLine();

				System.out.print("Escriba username: ");
				datos[3] = sc.nextLine();

				System.out.print("Escriba contraseña: ");
				datos[4] = sc.nextLine();

				System.out.print("Escriba telefono: ");
				datos[5] = sc.nextLine();

				System.out.print("Escriba direccion: ");
				datos[6] = sc.nextLine();

				System.out.print("Escriba correo: ");
				datos[7] = sc.nextLine();

				System.out.print("Escriba rol (0 - Administrador | 1 - Trabajador): ");
				datos[8] = sc.nextLine();

				controller.crearUsuario(datos);

				break;

			case 3:

				String[] datosMod = new String[9];

				System.out.print("Escriba DNI de usuario a modificar: ");
				datosMod[0] = sc.nextLine();

				System.out.print("Escriba nuevo nombre: ");
				datosMod[1] = sc.nextLine();

				System.out.print("Escriba nuevo apellidos: ");
				datosMod[2] = sc.nextLine();

				System.out.print("Escriba nuevo username: ");
				datosMod[3] = sc.nextLine();

				System.out.print("Escriba nuevo contraseña: ");
				datosMod[4] = sc.nextLine();

				System.out.print("Escriba nuevo telefono: ");
				datosMod[5] = sc.nextLine();

				System.out.print("Escriba nuevo direccion: ");
				datosMod[6] = sc.nextLine();

				System.out.print("Escriba nuevo correo: ");
				datosMod[7] = sc.nextLine();

				System.out.print("Escriba nuevo rol (0 - Administrador | 1 - Trabajador): ");
				datosMod[8] = sc.nextLine();

				controller.modificarUsuario(datosMod);

				break;

			case 4:

				String dniEliminar = "";

				System.out.println("Escriba DNI de usuario a eliminar: ");
				dniEliminar = sc.nextLine();

				controller.eliminarUsuario(dniEliminar);

				break;

			case 5:

				controller.getConsultas().forEach(consulta -> System.out.println(consulta));

				break;

			case 6:
				controller.getTemas().forEach(System.out::println);

				break;

			case 7:
				String[] datosTem = new String[3];
				System.out.println("Escriba cod");
				datosTem[0] = sc.nextLine();
				System.out.println("Nombre");
				datosTem[1] = sc.nextLine();
				System.out.println("Tipo");
				datosTem[2] = sc.nextLine();

				controller.crearTema(datosTem);

				break;

			case 8:
				String[] temDatos = new String[2];
				System.out.println("Nombre");
				temDatos[0] = sc.nextLine();
				System.out.println("Nuevo nombre");
				temDatos[1] = sc.nextLine();
				controller.modificarTema(temDatos);

				break;

			case 9:
				System.out.println("Nombre");
				String nombre = sc.nextLine();
				controller.eliminarTema(nombre);

				break;

			default:

				if (opcionMenu != 0) {

					System.out.println("Opcion incorrecta, vuelva a probar");

				} else {

					System.out.println("Menu administrador cerrado...");

				}

			}

		}

	}

	public static void mostrarMenuAdmins() {

		System.out.println("\n--- MENU ADMINISTRADOR ---\n");
		System.out.println("[1] Consultar usuarios");
		System.out.println("[2] Crear usuario");
		System.out.println("[3] Modificar usuario");
		System.out.println("[4] Eliminar usuario");
		System.out.println("[5] Revisar consultas (Permisos extra)");
		System.out.println("[6] Consultar temas");
		System.out.println("[7] Crear nuevo tema");
		System.out.println("[8] Modificar tema");
		System.out.println("[9] Eliminar tema");
		System.out.println("[0] SALIR");
		System.out.println("\n--- MENU ADMINISTRADOR ---\n");

	}

	public static void menuTrabajadores() throws SQLException {

		int opcionMenu = -1;

		while (opcionMenu != 0) {

			mostrarMenutrabajadores();

			System.out.print("Elija una opcion: ");
			opcionMenu = Integer.parseInt(sc.nextLine());

			switch (opcionMenu) {

			case 1:

				controller.getConsultas().forEach(admin -> System.out.println(admin.vistaTrabajador()));

				break;

			case 2:

				String[] consDatos = new String[5];

				System.out.println("codigo");
				consDatos[0] = sc.nextLine();
				System.out.println("idioma");
				consDatos[1] = sc.nextLine();
				consDatos[2] = "2020-03-12 08:11:34";
				consDatos[3] = "12345678A";
				consDatos[4] = "A000000001";

				controller.crearConsulta(consDatos);

				break;

			default:

				if (opcionMenu != 0) {

					System.out.println("Opcion incorrecta, vuelva a probar");

				} else {

					System.out.println("Menu administrador cerrado...");

				}

			}

		}

	}

	public static void mostrarMenutrabajadores() {

		System.out.println("\n--- MENU TRABAJADOR ---\n");
		System.out.println("[1] Revisar consultas (Permisos reducidos)");
		System.out.println("[2] Insertar consulta");
		System.out.println("[0] SALIR");
		System.out.println("\n--- MENU TRABAJADOR ---\n");

	}

}
