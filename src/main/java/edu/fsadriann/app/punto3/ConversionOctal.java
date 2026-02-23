package edu.fsadriann.app.punto3;

import edu.fsadriann.linkedlist.singly.singly.LinkedList;

public class ConversionOctal {

    // Decimal → Octal: divide entre 8 y guarda los residuos
    public static String decimalAOctal(String decimal) {
        if (decimal == null || decimal.isEmpty() || decimal.equals("0")) {
            return "0";
        }

        // Si cabe en un long, usa conversión nativa
        if (decimal.length() <= 18) {
            try {
                long num = Long.parseLong(decimal);
                return Long.toOctalString(num);
            } catch (NumberFormatException e) { }
        }

        LinkedList<Integer> numero = stringALista(decimal);
        LinkedList<Integer> resultadoOctal = new LinkedList<>();

        while (!esListaCero(numero)) {
            int residuo = dividirListaEntre8(numero);
            resultadoOctal.addFirst(residuo); // addFirst para que quede en el orden correcto
        }

        return listaAString(resultadoOctal);
    }

    // Octal → Decimal: método de Horner (resultado = resultado * 8 + dígito)
    public static String octalADecimal(String octal) {
        if (octal == null || octal.isEmpty() || octal.equals("0")) {
            return "0";
        }

        // Solo se permiten dígitos del 0 al 7
        for (char c : octal.toCharArray()) {
            if (c < '0' || c > '7') {
                throw new IllegalArgumentException(
                        "Dígito inválido '" + c + "': los octales solo usan 0-7");
            }
        }

        // Si cabe en un long, usa conversión nativa
        if (octal.length() <= 21) {
            try {
                long num = Long.parseLong(octal, 8);
                return String.valueOf(num);
            } catch (NumberFormatException e) { }
        }

        LinkedList<Integer> resultado = new LinkedList<>();
        resultado.add(0);

        for (char c : octal.toCharArray()) {
            int digito = c - '0';
            multiplicarListaPor8(resultado);
            sumarDigitoALista(resultado, digito);
        }

        return listaAString(resultado);
    }

    // Convierte un String numérico a lista de dígitos
    private static LinkedList<Integer> stringALista(String numero) {
        LinkedList<Integer> lista = new LinkedList<>();
        for (char c : numero.toCharArray()) {
            lista.add(c - '0');
        }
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

    // Retorna true si todos los dígitos son 0
    private static boolean esListaCero(LinkedList<Integer> lista) {
        var it = lista.iterator();
        while (it.hasNext()) {
            if (it.next() != 0) return false;
        }
        return true;
    }

    // Divide el número de la lista entre 8; deja el cociente en la lista y retorna el residuo
    private static int dividirListaEntre8(LinkedList<Integer> lista) {
        int carry = 0;
        LinkedList<Integer> cociente = new LinkedList<>();

        var it = lista.iterator();
        while (it.hasNext()) {
            int valor = carry * 10 + it.next();
            cociente.add(valor / 8);
            carry = valor % 8;
        }

        // Quitar ceros a la izquierda
        while (!cociente.isEmpty() && cociente.peek() == 0) cociente.poll();

        lista.clear();
        var iter = cociente.iterator();
        while (iter.hasNext()) lista.add(iter.next());

        return carry; // este es el dígito octal
    }

    // Multiplica el número de la lista por 8
    private static void multiplicarListaPor8(LinkedList<Integer> lista) {
        Object[] array = lista.toArray();
        int carry = 0;
        LinkedList<Integer> resultado = new LinkedList<>();

        for (int i = array.length - 1; i >= 0; i--) {
            int prod = (Integer) array[i] * 8 + carry;
            resultado.addFirst(prod % 10);
            carry = prod / 10;
        }

        while (carry > 0) {
            resultado.addFirst(carry % 10);
            carry /= 10;
        }

        lista.clear();
        var iter = resultado.iterator();
        while (iter.hasNext()) lista.add(iter.next());
    }

    // Suma un dígito simple al número de la lista
    private static void sumarDigitoALista(LinkedList<Integer> lista, int digito) {
        if (lista.isEmpty()) {
            lista.add(digito);
            return;
        }

        Object[] array = lista.toArray();
        int carry = digito;
        LinkedList<Integer> resultado = new LinkedList<>();

        for (int i = array.length - 1; i >= 0; i--) {
            int suma = (Integer) array[i] + carry;
            resultado.addFirst(suma % 10);
            carry = suma / 10;
        }

        if (carry > 0) resultado.addFirst(carry);

        lista.clear();
        var iter = resultado.iterator();
        while (iter.hasNext()) lista.add(iter.next());
    }
}