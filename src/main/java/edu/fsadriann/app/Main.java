package edu.fsadriann.app;

import edu.fsadriann.app.punto1.Conjuntos;
import edu.fsadriann.app.punto2.Estadistica;
import edu.fsadriann.app.punto2.Frecuencia;
import edu.fsadriann.app.punto3.ConversionOctal;
import edu.fsadriann.app.punto4.ConversionHexBin;
import edu.fsadriann.app.punto5.Calculadora;
import edu.fsadriann.app.punto6.CalcPolinomios;
import edu.fsadriann.linkedlist.singly.singly.LinkedList;

import java.util.Scanner;

public class Main {

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean salir = false;

        while (!salir) {
            System.out.println("------------------------------------------");
            System.out.println("       Quiz 1 - Estructuras de datos"      );
            System.out.println("------------------------------------------");
            System.out.println("1. Conjuntos (Intersección y Diferencia)");
            System.out.println("2. Estadística (Promedio, Mediana, Moda)");
            System.out.println("3. Conversión Decimal y Octal");
            System.out.println("4. Conversión Binario y Hexadecimal");
            System.out.println("5. Calculadora de Números Largos");
            System.out.println("6. Calculadora de Polinomios");
            System.out.println("0. Salir");
            System.out.println("------------------------------------------");
            System.out.print("Seleccione un punto: ");

            int opcion;
            try {
                opcion = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Opción inválida.");
                continue;
            }

            switch (opcion) {
                case 1: punto1(); break;
                case 2: punto2(); break;
                case 3: punto3(); break;
                case 4: punto4(); break;
                case 5: punto5(); break;
                case 6: punto6(); break;
                case 0: salir = true; System.out.println("¡Hasta luego!"); break;
                default: System.out.println("Opción inválida. Seleccione entre 0 y 6.");
            }
        }

        scanner.close();
    }

    // ── punto 1: Conjuntos ──────────────────────────────────────────────────

    static void punto1() {
        System.out.println("\n--- PUNTO 1: Conjuntos ---");
        System.out.println("1. Ingresar elementos manualmente");
        System.out.println("2. Cargar desde archivos");
        System.out.print("Seleccione: ");
        int op = leerInt();

        edu.fsadriann.linkedlist.singly.singly.LinkedList<Character> A;
        edu.fsadriann.linkedlist.singly.singly.LinkedList<Character> B;

        if (op == 2) {
            System.out.print("Ruta del archivo A: ");
            A = Conjuntos.cargarDesdeArchivo(scanner.nextLine().trim());
            System.out.print("Ruta del archivo B: ");
            B = Conjuntos.cargarDesdeArchivo(scanner.nextLine().trim());
        } else {
            System.out.print("Elementos del conjunto A (sin espacios): ");
            A = Conjuntos.cargarDesdeString(scanner.nextLine());
            System.out.print("Elementos del conjunto B (sin espacios): ");
            B = Conjuntos.cargarDesdeString(scanner.nextLine());
        }

        edu.fsadriann.linkedlist.singly.singly.LinkedList<Character> Q = Conjuntos.interseccion(A, B);
        edu.fsadriann.linkedlist.singly.singly.LinkedList<Character> R = Conjuntos.diferencia(A, B);

        System.out.println("\n--- RESULTADO ---");
        Conjuntos.imprimirConjunto("Q (A ∩ B)", Q);
        Conjuntos.imprimirConjunto("R (A \\ B)", R);
    }

    // ── punto 2: Estadística ────────────────────────────────────────────────

    static void punto2() {
        System.out.println("\n--- PUNTO 2: Estadística ---");
        System.out.println("1. Ingresar números manualmente");
        System.out.println("2. Cargar desde archivo");
        System.out.print("Seleccione: ");
        int op = leerInt();

        edu.fsadriann.linkedlist.doubly.doubly.LinkedList<Integer> numeros =
                new edu.fsadriann.linkedlist.doubly.doubly.LinkedList<>();

        if (op == 2) {
            System.out.print("Ruta del archivo: ");
            numeros = Estadistica.cargarDesdeArchivo(scanner.nextLine().trim());
        } else {
            System.out.println("Ingrese números separados por espacios (distintos de cero):");
            String[] nums = scanner.nextLine().split("\\s+");
            for (String n : nums) {
                try {
                    int v = Integer.parseInt(n.trim());
                    if (v != 0) numeros.add(v);
                } catch (NumberFormatException ignored) { }
            }
        }

        if (numeros.isEmpty()) { System.out.println("No hay datos."); return; }

        double promedio = Estadistica.calcularPromedio(numeros);
        edu.fsadriann.linkedlist.doubly.doubly.LinkedList<Frecuencia> frecuencias =
                Estadistica.calcularFrecuencias(numeros);
        int moda = Estadistica.calcularModa(numeros);
        numeros.sort(n -> n);
        double mediana = Estadistica.calcularMediana(numeros);

        System.out.println("\n--- RESULTADO ---");
        System.out.printf("Promedio : %.2f%n", promedio);
        System.out.printf("Mediana  : %.2f%n", mediana);
        System.out.printf("Moda     : %d%n", moda);
        Estadistica.imprimirFrecuencias(frecuencias, Math.min(10, frecuencias.size()));
    }

    // ── punto 3: Decimal y Octal ────────────────────────────────────────────

    static void punto3() {
        System.out.println("\n--- PUNTO 3: Decimal ↔ Octal ---");
        System.out.println("1. Decimal → Octal");
        System.out.println("2. Octal   → Decimal");
        System.out.print("Seleccione: ");
        int op = leerInt();

        try {
            if (op == 1) {
                System.out.print("Ingrese número DECIMAL: ");
                String decimal = scanner.nextLine().trim();
                if (!decimal.matches("\\d+")) { System.out.println("✗ Solo dígitos 0-9"); return; }
                String resultado = ConversionOctal.decimalAOctal(decimal);
                System.out.println("\n--- RESULTADO ---");
                System.out.println("Decimal : " + decimal);
                System.out.println("Octal   : " + resultado);
            } else if (op == 2) {
                System.out.print("Ingrese número OCTAL: ");
                String octal = scanner.nextLine().trim();
                String resultado = ConversionOctal.octalADecimal(octal);
                System.out.println("\n--- RESULTADO ---");
                System.out.println("Octal   : " + octal);
                System.out.println("Decimal : " + resultado);
            } else {
                System.out.println("Opción inválida.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ── punto 4: Binario y Hexadecimal ─────────────────────────────────────

    static void punto4() {
        System.out.println("\n--- PUNTO 4: Binario y Hexadecimal ---");
        System.out.println("1. Binario     → Hexadecimal");
        System.out.println("2. Hexadecimal → Binario");
        System.out.print("Seleccione: ");
        int op = leerInt();

        try {
            if (op == 1) {
                System.out.print("Ingrese número BINARIO: ");
                String binario = scanner.nextLine().trim();
                String resultado = ConversionHexBin.binarioAHexadecimal(binario);
                System.out.println("\n--- RESULTADO ---");
                System.out.println("Binario     : " + binario);
                System.out.println("Hexadecimal : " + resultado);
            } else if (op == 2) {
                System.out.print("Ingrese número HEXADECIMAL: ");
                String hex = scanner.nextLine().trim();
                String resultado = ConversionHexBin.hexadecimalABinario(hex);
                System.out.println("\n--- RESULTADO ---");
                System.out.println("Hexadecimal : " + hex);
                System.out.println("Binario     : " + resultado);
            } else {
                System.out.println("Opción inválida.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ── punto 5: Calculadora de números largos ──────────────────────────────

    static void punto5() {
        System.out.println("\n--- PUNTO 5: Calculadora de Números Largos ---");
        System.out.println("1. Suma");
        System.out.println("2. División");
        System.out.print("Seleccione: ");
        int op = leerInt();

        try {
            if (op == 1) {
                System.out.print("Primer número: ");
                String a = scanner.nextLine().trim();
                System.out.print("Segundo número: ");
                String b = scanner.nextLine().trim();
                if (!a.matches("\\d+") || !b.matches("\\d+")) { System.out.println("✗ Solo dígitos positivos"); return; }
                String resultado = Calculadora.sumar(a, b);
                System.out.println("\n--- RESULTADO ---");
                System.out.println(a + " + " + b + " = " + resultado);
            } else if (op == 2) {
                System.out.print("Dividendo: ");
                String dividendo = scanner.nextLine().trim();
                System.out.print("Divisor: ");
                String divisor = scanner.nextLine().trim();
                if (!dividendo.matches("\\d+") || !divisor.matches("\\d+")) { System.out.println("✗ Solo dígitos positivos"); return; }
                String[] resultado = Calculadora.dividir(dividendo, divisor);
                System.out.println("\n--- RESULTADO ---");
                System.out.println(dividendo + " ÷ " + divisor + " = " + resultado[0]);
                System.out.println("Residuo : " + resultado[1]);
            } else {
                System.out.println("Opción inválida.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ── punto 6: Calculadora de polinomios ─────────────────────────────────

    static void punto6() {
        System.out.println("\n--- PUNTO 6: Calculadora de Polinomios ---");
        System.out.println("Formato: <a0, a1, a2, ..., an>  (a0=término independiente)");
        System.out.println("Ejemplo: 12x^5+3x^3-x+6  →  <6, -1, 0, 3, 0, 12>");
        System.out.println("1. Evaluar polinomio");
        System.out.println("2. Integrar polinomio");
        System.out.println("3. Sumar dos polinomios");
        System.out.print("Seleccione: ");
        int op = leerInt();

        try {
            if (op == 1) {
                System.out.print("Ingrese el polinomio: ");
                LinkedList<Double> pol = CalcPolinomios.parsearPolinomio(scanner.nextLine().trim());
                System.out.print("Valor de x: ");
                double x = Double.parseDouble(scanner.nextLine().trim());
                double resultado = CalcPolinomios.evaluar(pol, x);
                System.out.println("\n--- RESULTADO ---");
                System.out.println("P(x)    = " + CalcPolinomios.polinomioAString(pol));
                System.out.println("P(" + x + ") = " + resultado);
            } else if (op == 2) {
                System.out.print("Ingrese el polinomio: ");
                LinkedList<Double> pol = CalcPolinomios.parsearPolinomio(scanner.nextLine().trim());
                LinkedList<Double> integral = CalcPolinomios.integrar(pol);
                System.out.println("\n--- RESULTADO ---");
                System.out.println("P(x)  = " + CalcPolinomios.polinomioAString(pol));
                System.out.println("∫P(x) = " + CalcPolinomios.polinomioAString(integral) + " + C");
            } else if (op == 3) {
                System.out.print("Primer polinomio: ");
                LinkedList<Double> polA = CalcPolinomios.parsearPolinomio(scanner.nextLine().trim());
                System.out.print("Segundo polinomio: ");
                LinkedList<Double> polB = CalcPolinomios.parsearPolinomio(scanner.nextLine().trim());
                LinkedList<Double> suma = CalcPolinomios.sumar(polA, polB);
                System.out.println("\n--- RESULTADO ---");
                System.out.println("P(x)      = " + CalcPolinomios.polinomioAString(polA));
                System.out.println("Q(x)      = " + CalcPolinomios.polinomioAString(polB));
                System.out.println("P(x)+Q(x) = " + CalcPolinomios.polinomioAString(suma));
            } else {
                System.out.println("Opción inválida.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Error: formato inválido. Use <a0, a1, ..., an>");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // Lee un entero desde consola
    static int leerInt() {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}