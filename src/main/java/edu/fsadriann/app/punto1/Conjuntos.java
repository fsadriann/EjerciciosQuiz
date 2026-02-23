package edu.fsadriann.app.punto1;

import edu.fsadriann.linkedlist.singly.singly.LinkedList;
import edu.fsadriann.model.iterator.Iterator;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

/**
 * Punto 1 - Operaciones de conjuntos: intersección y diferencia.
 * Usa LinkedList simple para recorrido secuencial.
 *
 * Intersección (A ∩ B): elementos que están en A y también en B, sin repetidos.
 * Diferencia   (A \ B): elementos que están en A pero no en B, sin repetidos.
 */
public class Conjuntos {

    public static LinkedList<Character> cargarDesdeArchivo(String nombreArchivo) {
        LinkedList<Character> lista = new LinkedList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(nombreArchivo))) {
            int c;
            while ((c = br.read()) != -1) {
                char caracter = (char) c;
                if (!Character.isWhitespace(caracter)) {
                    lista.add(caracter);
                }
            }
            System.out.println("✓ Archivo '" + nombreArchivo + "' cargado exitosamente (" + lista.size() + " caracteres)");
        } catch (IOException e) {
            System.err.println("✗ Error al leer archivo: " + e.getMessage());
        }
        return lista;
    }

    public static LinkedList<Character> cargarDesdeString(String datos) {
        LinkedList<Character> lista = new LinkedList<>();
        for (char c : datos.toCharArray()) {
            if (!Character.isWhitespace(c)) {
                lista.add(c);
            }
        }
        return lista;
    }

    public static LinkedList<Character> interseccion(LinkedList<Character> A, LinkedList<Character> B) {
        LinkedList<Character> resultado = new LinkedList<>();
        LinkedList<Character> procesados = new LinkedList<>();

        Iterator<Character> iteradorA = A.iterator();
        while (iteradorA.hasNext()) {
            Character elemento = iteradorA.next();
            if (!procesados.contains(elemento) && B.contains(elemento)) {
                resultado.add(elemento);
                procesados.add(elemento);
            }
        }
        return resultado;
    }

    public static LinkedList<Character> diferencia(LinkedList<Character> A, LinkedList<Character> B) {
        LinkedList<Character> resultado = new LinkedList<>();
        LinkedList<Character> procesados = new LinkedList<>();

        Iterator<Character> iteradorA = A.iterator();
        while (iteradorA.hasNext()) {
            Character elemento = iteradorA.next();
            if (!procesados.contains(elemento) && !B.contains(elemento)) {
                resultado.add(elemento);
                procesados.add(elemento);
            }
        }
        return resultado;
    }

    public static void imprimirConjunto(String nombre, LinkedList<Character> lista) {
        System.out.print(nombre + " = {");
        Iterator<Character> iter = lista.iterator();
        boolean primero = true;
        while (iter.hasNext()) {
            if (!primero) System.out.print(",");
            System.out.print(iter.next());
            primero = false;
        }
        System.out.println("}");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("PUNTO 1: OPERACIONES DE CONJUNTOS - Intersección y Diferencia");
        System.out.println("─".repeat(50));
        System.out.println("Opciones:");
        System.out.println("  1. Ingresar elementos manualmente");
        System.out.println("  2. Cargar desde archivos");
        System.out.print("Seleccione una opción: ");
        int opcion = Integer.parseInt(scanner.nextLine().trim());

        LinkedList<Character> A;
        LinkedList<Character> B;

        if (opcion == 2) {
            System.out.print("Ruta del archivo A: ");
            A = cargarDesdeArchivo(scanner.nextLine().trim());
            System.out.print("Ruta del archivo B: ");
            B = cargarDesdeArchivo(scanner.nextLine().trim());
        } else {
            System.out.print("Ingrese elementos del conjunto A (sin espacios): ");
            A = cargarDesdeString(scanner.nextLine());
            System.out.print("Ingrese elementos del conjunto B (sin espacios): ");
            B = cargarDesdeString(scanner.nextLine());
        }

        System.out.println("\nPROCESANDO CONJUNTOS...");

        long inicio = System.currentTimeMillis();
        LinkedList<Character> Q = interseccion(A, B);
        long tiempoInterseccion = System.currentTimeMillis() - inicio;

        inicio = System.currentTimeMillis();
        LinkedList<Character> R = diferencia(A, B);
        long tiempoDiferencia = System.currentTimeMillis() - inicio;

        System.out.println("\nRESULTADOS:");
        System.out.println("─".repeat(50));
        imprimirConjunto("Q (A ∩ B)", Q);
        imprimirConjunto("R (A \\ B)", R);

        System.out.println("\nTIEMPO DE EJECUCIÓN:");
        System.out.println("─".repeat(50));
        System.out.println("Intersección: " + tiempoInterseccion + " ms");
        System.out.println("Diferencia:   " + tiempoDiferencia + " ms");

        System.out.println("\nESTADÍSTICAS:");
        System.out.println("─".repeat(50));
        System.out.println("Tamaño de A: " + A.size() + " elementos");
        System.out.println("Tamaño de B: " + B.size() + " elementos");
        System.out.println("Tamaño de Q: " + Q.size() + " elementos");
        System.out.println("Tamaño de R: " + R.size() + " elementos");

        scanner.close();
    }
}