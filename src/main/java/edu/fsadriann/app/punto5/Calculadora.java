package edu.fsadriann.app.punto5;

import edu.fsadriann.linkedlist.singly.singly.LinkedList;

public class Calculadora {

    // Suma dos números muy grandes representados como String
    public static String sumar(String a, String b) {
        if (a == null || a.isEmpty()) return b;
        if (b == null || b.isEmpty()) return a;

        LinkedList<Integer> listaA = stringALista(a);
        LinkedList<Integer> listaB = stringALista(b);
        LinkedList<Integer> resultado = new LinkedList<>();

        Object[] arrayA = listaA.toArray();
        Object[] arrayB = listaB.toArray();

        int i = arrayA.length - 1;
        int j = arrayB.length - 1;
        int carry = 0;

        // Suma dígito por dígito de derecha a izquierda
        while (i >= 0 || j >= 0 || carry > 0) {
            int digitoA = (i >= 0) ? (Integer) arrayA[i--] : 0;
            int digitoB = (j >= 0) ? (Integer) arrayB[j--] : 0;
            int suma = digitoA + digitoB + carry;
            resultado.addFirst(suma % 10);
            carry = suma / 10;
        }

        return listaAString(resultado);
    }

    // Divide dos números muy grandes representados como String, retorna cociente y residuo
    public static String[] dividir(String dividendo, String divisor) {
        if (divisor == null || divisor.equals("0")) {
            throw new IllegalArgumentException("No se puede dividir entre cero");
        }
        if (esMenor(dividendo, divisor)) {
            return new String[]{"0", dividendo}; // cociente=0, residuo=dividendo
        }

        // División larga dígito a dígito
        LinkedList<Integer> cociente = new LinkedList<>();
        String parcial = "";

        for (char c : dividendo.toCharArray()) {
            parcial = parcial.equals("0") ? String.valueOf(c) : parcial + c;

            // Cuántas veces cabe el divisor en el parcial actual
            int veces = 0;
            while (!esMenor(parcial, divisor)) {
                parcial = restar(parcial, divisor);
                veces++;
            }
            cociente.add(veces);
        }

        // Quitar ceros a la izquierda del cociente
        while (!cociente.isEmpty() && cociente.peek() == 0) cociente.poll();

        String resultadoCociente = cociente.isEmpty() ? "0" : listaAString(cociente);
        String residuo = parcial.isEmpty() ? "0" : parcial;

        return new String[]{resultadoCociente, residuo};
    }

    // Resta b de a (asume a >= b)
    private static String restar(String a, String b) {
        Object[] arrayA = stringALista(a).toArray();
        Object[] arrayB = stringALista(b).toArray();

        LinkedList<Integer> resultado = new LinkedList<>();
        int i = arrayA.length - 1;
        int j = arrayB.length - 1;
        int borrow = 0;

        while (i >= 0) {
            int digitoA = (Integer) arrayA[i--];
            int digitoB = (j >= 0) ? (Integer) arrayB[j--] : 0;
            int diff = digitoA - digitoB - borrow;
            if (diff < 0) {
                diff += 10;
                borrow = 1;
            } else {
                borrow = 0;
            }
            resultado.addFirst(diff);
        }

        // Quitar ceros a la izquierda
        while (!resultado.isEmpty() && resultado.peek() == 0) resultado.poll();

        return resultado.isEmpty() ? "0" : listaAString(resultado);
    }

    // Retorna true si a < b
    private static boolean esMenor(String a, String b) {
        if (a.length() != b.length()) return a.length() < b.length();
        return a.compareTo(b) < 0;
    }

    // Convierte un String numérico a lista de dígitos
    private static LinkedList<Integer> stringALista(String numero) {
        LinkedList<Integer> lista = new LinkedList<>();
        for (char c : numero.toCharArray()) lista.add(c - '0');
        return lista;
    }

    // Convierte la lista de dígitos a String
    private static String listaAString(LinkedList<Integer> lista) {
        if (lista.isEmpty()) return "0";
        StringBuilder sb = new StringBuilder();
        var it = lista.iterator();
        while (it.hasNext()) sb.append(it.next());
        return sb.toString();
    }
}