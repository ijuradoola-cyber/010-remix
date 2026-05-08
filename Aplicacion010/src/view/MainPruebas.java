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
		
		try {
			
			controller.getAdministradores().forEach(admin -> System.out.println(admin));
			
		} catch (SQLException e) {
			
			System.out.println("Error en main de pruebas");
			
		}
		
		System.out.println("\n -------------------------- SEPARACION -------------------------- \n");
		
		try {
			
			controller.getTrabajadores().forEach(admin -> System.out.println(admin));
			
		} catch (SQLException e) {
			
			System.out.println("Error en main de pruebas");
			
		}
		
		while (opcionMenu != 0) {
			
			System.out.println("\nMenu prueba:\n");
			System.out.println("[1] Menu administrador");
			System.out.println("[2] Menu trabajador");
			System.out.println("[0] SALIR\n");
			
			System.out.print("\nElija una opcion:");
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
					
					
					
					break;
					
				case 2:
					
					
					
					break;
					
				case 3:
					
					
					
					break;
					
				case 4:
					
					
					
					break;
					
				case 5:
					
					controller.getConsultas().forEach(admin -> System.out.println(admin));
					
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
		System.out.println("[0] SALIR");
		System.out.println("\n--- MENU TRABAJADOR ---\n");
		
	}
	

}
