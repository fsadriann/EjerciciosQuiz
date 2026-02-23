package edu.fsadriann.app.punto2;

import edu.fsadriann.linkedlist.doubly.doubly.LinkedList;
import edu.fsadriann.model.iterator.Iterator;
import edu.fsadriann.app.punto2.Frecuencia;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

/**
 * Punto 2 - Estadística: Promedio, Mediana, Moda y Frecuencia.
 */
public class Estadistica {

    public static LinkedList<Integer> cargarDesdeArchivo(String nombreArchivo) {
        LinkedList<Integer> lista = new LinkedList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(nombreArchivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] numeros = linea.trim().split("\\s+");
                for (String num : numeros) {
                    try {
                        int valor = Integer.parseInt(num.trim());
                        if (valor != 0) {
                            lista.add(valor);
                        }
                    } catch (NumberFormatException e) {
                        // ignorar valores no numéricos
                    }
                }
            }
            System.out.println("Archivo cargado: " + lista.size() + " números");
        } catch (IOException e) {
            System.err.println("Error al leer archivo: " + e.getMessage());
        }
        return lista;
    }

    public static double calcularPromedio(LinkedList<Integer> lista) {
        if (lista.isEmpty()) return 0.0;

        long suma = 0;
        Iterator<Integer> iterator = lista.iterator();
        while (iterator.hasNext()) {
            suma += iterator.next();
        }
        return (double) suma / lista.size();
    }

    public static double calcularMediana(LinkedList<Integer> lista) {
        if (lista.isEmpty()) return 0.0;

        int size = lista.size();

        if (size % 2 == 1) {
            int pos = size / 2;
            Iterator<Integer> iterator = lista.iterator();
            for (int i = 0; i < pos; i++) {
                iterator.next();
            }
            return iterator.next();
        } else {
            int pos1 = (size / 2) - 1;
            int pos2 = size / 2;

            Iterator<Integer> iterator = lista.iterator();
            int valor1 = 0, valor2 = 0;

            for (int i = 0; i <= pos2; i++) {
                int valor = iterator.next();
                if (i == pos1) valor1 = valor;
                if (i == pos2) valor2 = valor;
            }
            return (valor1 + valor2) / 2.0;
        }
    }

    public static LinkedList<Frecuencia> calcularFrecuencias(LinkedList<Integer> lista) {
        LinkedList<Frecuencia> frecuencias = new LinkedList<>();

        Iterator<Integer> iterator = lista.iterator();
        while (iterator.hasNext()) {
            int numero = iterator.next();
            boolean encontrado = false;

            Iterator<Frecuencia> iterFrec = frecuencias.iterator();
            while (iterFrec.hasNext()) {
                Frecuencia f = iterFrec.next();
                if (f.numero == numero) {
                    f.conteo++;
                    encontrado = true;
                    break;
                }
            }

            if (!encontrado) {
                frecuencias.add(new Frecuencia(numero, 1));
            }
        }
        return frecuencias;
    }

    public static int calcularModa(LinkedList<Integer> lista) {
        if (lista.isEmpty()) return 0;

        LinkedList<Frecuencia> frecuencias = calcularFrecuencias(lista);
        int maxFrecuencia = 0;
        int moda = 0;

        Iterator<Frecuencia> iterator = frecuencias.iterator();
        while (iterator.hasNext()) {
            Frecuencia f = iterator.next();
            if (f.conteo > maxFrecuencia) {
                maxFrecuencia = f.conteo;
                moda = f.numero;
            }
        }
        return moda;
    }

    public static void imprimirFrecuencias(LinkedList<Frecuencia> frecuencias, int limite) {
        // Ordenar por conteo descendente con bubble sort
        LinkedList<Frecuencia> ordenadas = new LinkedList<>();
        Iterator<Frecuencia> iterator = frecuencias.iterator();
        while (iterator.hasNext()) {
            ordenadas.add(iterator.next());
        }

        boolean swapped;
        do {
            swapped = false;
            Iterator<Frecuencia> iter = ordenadas.iterator();
            Frecuencia prev = null;
            while (iter.hasNext()) {
                Frecuencia actual = iter.next();
                if (prev != null && prev.conteo < actual.conteo) {
                    int tempNum = prev.numero;
                    int tempCont = prev.conteo;
                    prev.numero = actual.numero;
                    prev.conteo = actual.conteo;
                    actual.numero = tempNum;
                    actual.conteo = tempCont;
                    swapped = true;
                }
                prev = actual;
            }
        } while (swapped);

        System.out.println("\nTOP " + limite + " NÚMEROS MÁS FRECUENTES:");
        System.out.println("─".repeat(50));

        Iterator<Frecuencia> iter = ordenadas.iterator();
        int count = 0;
        while (iter.hasNext() && count < limite) {
            Frecuencia f = iter.next();
            System.out.printf("%2d. Número %d aparece %d veces%n", (count + 1), f.numero, f.conteo);
            count++;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("PUNTO 2: Promedio, Mediana, Moda y Frecuencia");
        System.out.println("─".repeat(50));
        System.out.println("Opciones:");
        System.out.println("  1. Ingresar números manualmente");
        System.out.println("  2. Cargar desde archivo");
        System.out.print("Seleccione una opción: ");
        int opcion = Integer.parseInt(scanner.nextLine().trim());

        LinkedList<Integer> numeros = new LinkedList<>();

        if (opcion == 2) {
            System.out.print("Ruta del archivo: ");
            numeros = cargarDesdeArchivo(scanner.nextLine().trim());
        } else {
            System.out.println("Ingrese números enteros separados por espacios (diferente de cero):");
            String linea = scanner.nextLine();
            String[] nums = linea.split("\\s+");
            for (String n : nums) {
                try {
                    int valor = Integer.parseInt(n.trim());
                    if (valor != 0) numeros.add(valor);
                } catch (NumberFormatException e) {
                    // ignorar valores no numéricos
                }
            }
        }

        if (numeros.isEmpty()) {
            System.out.println("✗ No hay datos para procesar.");
            scanner.close();
            return;
        }

        System.out.println("\n" + "═".repeat(50));
        System.out.println("CALCULANDO ESTADÍSTICAS...");
        System.out.println("═".repeat(50));

        double promedio = calcularPromedio(numeros);
        LinkedList<Frecuencia> frecuencias = calcularFrecuencias(numeros);
        int moda = calcularModa(numeros);

        System.out.println("→ Ordenando datos para calcular mediana...");
        numeros.sort(n -> n);
        double mediana = calcularMediana(numeros);

        System.out.println("\nRESULTADOS:");
        System.out.println("═".repeat(50));
        System.out.printf(" Promedio: %.2f%n", promedio);
        System.out.printf(" Mediana:  %.2f%n", mediana);
        System.out.printf(" Moda:     %d%n", moda);
        System.out.printf(" Total de números: %d%n", numeros.size());
        System.out.printf(" Números únicos:   %d%n", frecuencias.size());

        imprimirFrecuencias(frecuencias, Math.min(10, frecuencias.size()));

        scanner.close();
    }
}