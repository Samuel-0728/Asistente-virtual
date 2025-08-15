import java.time.LocalTime;
import java.util.Scanner;

public class Main {

    public static final int SALUDAR = 1;
    public static final int REGISTRAR_USUARIO = 2;
    public static final int MOSTRAR_USUARIOS = 3;
    public static final int ELIMINAR_USUARIO = 4;

    public static String[] usuarios = new String[10];

    public static void registrarUsuario(String nombre) {
        for (int posicion = 0; posicion < usuarios.length; posicion++) {
            if (usuarios[posicion] == null) {
                usuarios[posicion] = nombre;
                System.out.println("Usuario registrado con éxito.");
                return;
            }
        }
        System.out.println("La lista de usuarios está llena.");
    }

    public static void mostrarUsuarios() {
        boolean hayUsuarios = false;
        for (int posicion = 0; posicion < usuarios.length; posicion++) {
            if (usuarios[posicion] != null) {
                System.out.println((posicion + 1) + ". " + usuarios[posicion]);
                hayUsuarios = true;
            }
        }
        if (!hayUsuarios) {
            System.out.println("No hay usuarios registrados.");
        }
    }

    public static void eliminarUsuario(String nombre) {
        for (int posicion = 0; posicion < usuarios.length; posicion++) {
            if (usuarios[posicion] != null && usuarios[posicion].equalsIgnoreCase(nombre)) {
                usuarios[posicion] = null;
                System.out.println("Usuario eliminado con éxito.");
                return;
            }
        }
        System.out.println("No se encontró el usuario.");
    }

    public static void saludarSegunHora(String nombre) {
        LocalTime ahora = LocalTime.now();
        int hora = ahora.getHour();

        if (hora >= 5 && hora < 12) {
            System.out.println("Buenos días " + nombre);
        } else if (hora >= 12 && hora < 18) {
            System.out.println("Buenas tardes " + nombre);
        } else {
            System.out.println("Buenas noches " + nombre);
        }
    }

    public static void main(String[] args) {
        System.out.println("Hola, ¿cómo te llamas?");
        Scanner scannerText = new Scanner(System.in);
        Scanner scannerNumero = new Scanner(System.in);
        String nombre = scannerText.nextLine();
        saludarSegunHora(nombre); // Nuevo saludo con hora

        boolean continuar = true;
        while (continuar) {
            System.out.println("\n¿Qué quieres hacer?");
            System.out.println("1. Saludar");
            System.out.println("2. Registrar usuario");
            System.out.println("3. Mostrar usuarios");
            System.out.println("4. Eliminar usuario");
            System.out.println("5. Salir");

            int opcion = scannerNumero.nextInt();
            scannerNumero.nextLine(); // Evitar problemas con nextLine()

            switch (opcion) {
                case SALUDAR:
                    saludarSegunHora(nombre);
                    break;
                case REGISTRAR_USUARIO:
                    System.out.println("Ingresa el nombre del usuario:");
                    String nombreUsuario = scannerText.nextLine();
                    registrarUsuario(nombreUsuario);
                    break;
                case MOSTRAR_USUARIOS:
                    System.out.println("Usuarios registrados:");
                    mostrarUsuarios();
                    break;
                case ELIMINAR_USUARIO:
                    System.out.println("Ingresa el nombre del usuario a eliminar:");
                    String nombreEliminar = scannerText.nextLine();

                    // Confirmación antes de eliminar
                    System.out.println("¿Estás seguro que quieres eliminar a '" + nombreEliminar + "'? (s/n)");
                    String confirmacion = scannerText.nextLine();

                    if (confirmacion.equalsIgnoreCase("s")) {
                        eliminarUsuario(nombreEliminar);
                    } else {
                        System.out.println("Eliminación cancelada.");
                    }
                    break;
                case 5:
                    System.out.println("Adiós");
                    continuar = false;
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        }
    }
}
