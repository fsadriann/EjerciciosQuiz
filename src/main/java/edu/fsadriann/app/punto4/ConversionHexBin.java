package edu.fsadriann.app.punto4;

import edu.fsadriann.linkedlist.singly.singly.LinkedList;
public class ConversionHexBin {

    private static final char[] HEX_CHARS = {'0','1','2','3','4','5','6','7','8','9','A','B','C','D','E','F'};

    // Binario → Hexadecimal: agrupa bits de 4 en 4 de derecha a izquierda
    public static String binarioAHexadecimal(String binario) {
        if (binario == null || binario.isEmpty() || binario.equals("0")) return "0";

        // Validar que solo tenga 0s y 1s
        for (char c : binario.toCharArray()) {
            if (c != '0' && c != '1') {
                throw new IllegalArgumentException("Dígito inválido '" + c + "': solo se permiten 0 y 1");
            }
        }

        // Rellenar con ceros a la izquierda para que sea múltiplo de 4
        int padding = (4 - binario.length() % 4) % 4;
        StringBuilder padded = new StringBuilder();
        for (int i = 0; i < padding; i++) padded.append('0');
        padded.append(binario);

        LinkedList<Character> resultado = new LinkedList<>();

        // Cada grupo de 4 bits se convierte en un dígito hex
        for (int i = 0; i < padded.length(); i += 4) {
            String grupo = padded.substring(i, i + 4);
            int valor = Integer.parseInt(grupo, 2);
            resultado.add(HEX_CHARS[valor]);
        }

        return listaAString(resultado);
    }

    // Hexadecimal → Binario: cada dígito hex se convierte en 4 bits
    public static String hexadecimalABinario(String hex) {
        if (hex == null || hex.isEmpty() || hex.equals("0")) return "0";

        String hexUpper = hex.toUpperCase();
        LinkedList<String> resultado = new LinkedList<>();

        for (char c : hexUpper.toCharArray()) {
            int valor = Character.digit(c, 16);
            if (valor == -1) {
                throw new IllegalArgumentException("Dígito inválido '" + c + "': no es hexadecimal");
            }
            // Convertir a 4 bits con padding
            String bits = Integer.toBinaryString(valor);
            StringBuilder group = new StringBuilder();
            for (int i = bits.length(); i < 4; i++) group.append('0');
            group.append(bits);
            resultado.add(group.toString());
        }

        // Unir todos los grupos de bits
        StringBuilder sb = new StringBuilder();
        var it = resultado.iterator();
        while (it.hasNext()) sb.append(it.next());

        // Quitar ceros a la izquierda
        String binario = sb.toString().replaceFirst("^0+(?!$)", "");
        return binario;
    }

    // Convierte una LinkedList<Character> a String
    private static String listaAString(LinkedList<Character> lista) {
        if (lista.isEmpty()) return "0";
        StringBuilder sb = new StringBuilder();
        var it = lista.iterator();
        while (it.hasNext()) sb.append(it.next());
        return sb.toString();
    }
}