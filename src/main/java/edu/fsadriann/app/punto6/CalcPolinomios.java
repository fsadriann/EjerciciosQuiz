package edu.fsadriann.app.punto6;

import edu.fsadriann.linkedlist.singly.singly.LinkedList;

public class CalcPolinomios {

    // Parsea un String como "<6, -1, 0, 3, 0, 12>" a LinkedList de coeficientes
    // El índice 0 es el término independiente, el último es el de mayor grado
    public static LinkedList<Double> parsearPolinomio(String input) {
        // Quitar los caracteres < y > y espacios
        String limpio = input.replace("<", "").replace(">", "").trim();
        String[] partes = limpio.split(",");

        LinkedList<Double> coeficientes = new LinkedList<>();
        for (String parte : partes) {
            coeficientes.add(Double.parseDouble(parte.trim()));
        }
        return coeficientes;
    }

    // Evalúa el polinomio en un valor x usando el método de Horner
    public static double evaluar(LinkedList<Double> coeficientes, double x) {
        Object[] array = coeficientes.toArray();
        // array[0] = término independiente, array[n] = coeficiente de mayor grado
        // Horner de mayor a menor grado
        double resultado = (Double) array[array.length - 1];
        for (int i = array.length - 2; i >= 0; i--) {
            resultado = resultado * x + (Double) array[i];
        }
        return resultado;
    }

    // Integra el polinomio indefinidamente (constante de integración = 0)
    // Si p(x) = a0 + a1*x + ... + an*x^n
    // entonces ∫p(x)dx = a0*x + (a1/2)*x^2 + ... + (an/(n+1))*x^(n+1)
    public static LinkedList<Double> integrar(LinkedList<Double> coeficientes) {
        LinkedList<Double> resultado = new LinkedList<>();
        resultado.add(0.0); // constante de integración = 0

        Object[] array = coeficientes.toArray();
        for (int i = 0; i < array.length; i++) {
            resultado.add((Double) array[i] / (i + 1));
        }
        return resultado;
    }

    // Suma dos polinomios
    public static LinkedList<Double> sumar(LinkedList<Double> a, LinkedList<Double> b) {
        Object[] arrayA = a.toArray();
        Object[] arrayB = b.toArray();

        int maxLen = Math.max(arrayA.length, arrayB.length);
        LinkedList<Double> resultado = new LinkedList<>();

        for (int i = 0; i < maxLen; i++) {
            double coefA = (i < arrayA.length) ? (Double) arrayA[i] : 0.0;
            double coefB = (i < arrayB.length) ? (Double) arrayB[i] : 0.0;
            resultado.add(coefA + coefB);
        }
        return resultado;
    }

    // Convierte el polinomio a String legible: 12x^5 + 3x^3 - x + 6
    public static String polinomioAString(LinkedList<Double> coeficientes) {
        Object[] array = coeficientes.toArray();
        StringBuilder sb = new StringBuilder();

        // Recorremos de mayor grado a menor para mostrar en forma estándar
        for (int i = array.length - 1; i >= 0; i--) {
            double coef = (Double) array[i];
            if (coef == 0) continue;

            // Signo
            if (sb.length() > 0) {
                sb.append(coef > 0 ? " + " : " - ");
                coef = Math.abs(coef);
            }

            // Coeficiente y variable
            if (i == 0) {
                // Término independiente
                sb.append(formatearCoef(coef));
            } else if (i == 1) {
                sb.append(coef == 1.0 ? "x" : formatearCoef(coef) + "x");
            } else {
                sb.append(coef == 1.0 ? "x^" + i : formatearCoef(coef) + "x^" + i);
            }
        }

        return sb.length() == 0 ? "0" : sb.toString();
    }

    // Formatea el coeficiente: si es entero lo muestra sin decimales
    private static String formatearCoef(double coef) {
        if (coef == Math.floor(coef)) return String.valueOf((long) coef);
        return String.format("%.4f", coef).replaceAll("0+$", "").replaceAll("\\.$", "");
    }
}