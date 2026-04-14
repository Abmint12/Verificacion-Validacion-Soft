package u1s2tareadiseñoycasospruebas;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author Zambrano Valverde Luis
 */
public class U1S2TareaDiseñoyCasosPruebas {

    private ArrayList<String> lista = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);

    //menu
    public void menu() {
        int op;
        do {
            System.out.println("\n --GESTOR DE PALABRAS---");
            System.out.println("1. Ingresar palabra");
            System.out.println("2. Buscar palabra");
            System.out.println("3. Eliminar palabra");
            System.out.println("4. Editar palabra");
            System.out.println("5. Salir");
            op = Integer.parseInt(sc.nextLine().trim());
            switch (op) {
                case 1:
                    ingresar();
                    break;
                case 2:
                    buscar();
                    break;
                case 3:
                    eliminar();
                    break;
                case 4:
                    editar();
                    break;
                case 5:
                    System.out.println("Hasta luego.");
                    break;
                default:
                    System.out.println("Opción invalida.");
            }
        } while (op != 5);
    }

    private void ingresar() {
        System.out.print("Palabra a ingresar: ");
        String p = sc.nextLine().trim();
        if (p.isEmpty()) {
            System.out.print("ERROR: La palabra no puede ser vacia");
            return;
        }
        if (lista.contains(p)) {
            System.out.println("ERROR: La palabra ya existe en la lista.");
            return;
        }
        lista.add(p);
        System.out.println("OK. Palabra[" + p + "] agregada. Total: " + lista.size());
    }

    private void buscar() {
        System.out.print("Palabra a buscar: ");
        String p = sc.nextLine().trim();
        if (p.isEmpty()) {
            System.out.println("ERROR: Ingrese una palabra para buscar.");
            return;
        }
        boolean encontrada = lista.stream()
                .anyMatch(w -> w.equalsIgnoreCase(p));
        System.out.println(encontrada
                ? "OK: La palabra '" + p + "' SÍ existe en la lista."
                : "INFO: La palabra '" + p + "' NO existe en la lista.");
    }

    private void eliminar() {
        if (lista.isEmpty()) {
            System.out.println("INFO: La lista está vacía.");
            return;
        }
        System.out.print("Palabra a eliminar: ");
        String p = sc.nextLine().trim();
        if (lista.remove(p)) {
            System.out.println("OK: Palabra '" + p + "' eliminada.");
        } else {
            System.out.println("ERROR: Palabra[" + p + "] no encontrada.");
        }
    }

    private void editar() {

        System.out.print("Palabra a editar: ");
        String vieja = sc.nextLine().trim();
        if (!lista.contains(vieja)) {
            System.out.println("ERROR: Palabra '" + vieja + "' no existe.");
            return;
        }
        System.out.print("Nueva palabra: ");
        String nueva = sc.nextLine().trim();
        if (nueva.isEmpty()) {
            System.out.println("ERROR: La nueva palabra no puede ser vacía.");
            return;
        }
        if (lista.contains(nueva)) {
            System.out.println("ERROR: '" + nueva + "' ya existe en la lista.");
            return;
        }
        lista.set(lista.indexOf(vieja), nueva);
        System.out.println("OK: '" + vieja + "' reemplazada por '" + nueva + "'.");
    }

    public static void main(String[] args) {
        new U1S2TareaDiseñoyCasosPruebas().menu();
    }

}
