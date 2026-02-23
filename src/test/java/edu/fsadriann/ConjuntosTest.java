package edu.fsadriann;

import edu.fsadriann.app.punto1.Conjuntos;
import edu.fsadriann.linkedlist.singly.singly.LinkedList;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ConjuntosTest {

    private LinkedList<Character> A;
    private LinkedList<Character> B;

    @BeforeEach
    void setUp() {
        A = new LinkedList<>();
        B = new LinkedList<>();

        for (char c : new char[]{'g','a','t','a','c','a','o','c','g','t','a','c','g','t','t','a','c','a','g','t','c','a','c','c','a','t','b'}) {
            A.add(c);
        }

        for (char c : new char[]{'t','a','t','c','a','a','t','c','a','a','c','a','t','a','a','a','t','t','c','a','c','a','t'}) {
            B.add(c);
        }
    }

    // --- Tests de cargarDesdeString ---

    @Test
    void cargarDesdeString_debeCargaCaracteresCorrectamente() {
        LinkedList<Character> lista = Conjuntos.cargarDesdeString("gataco");
        assertEquals(6, lista.size());
    }

    @Test
    void cargarDesdeString_debeIgnorarEspacios() {
        LinkedList<Character> lista = Conjuntos.cargarDesdeString("g a t a c o");
        assertEquals(6, lista.size());
    }

    @Test
    void cargarDesdeString_conStringVacio_debeRetornarListaVacia() {
        LinkedList<Character> lista = Conjuntos.cargarDesdeString("");
        assertTrue(lista.isEmpty());
    }

    // --- Tests de intersección ---

    @Test
    void interseccion_debeContenerElementosEnAmbos() {
        LinkedList<Character> resultado = Conjuntos.interseccion(A, B);
        assertTrue(resultado.contains('a'));
        assertTrue(resultado.contains('t'));
        assertTrue(resultado.contains('c'));
    }

    @Test
    void interseccion_noDebeContenerElementosSoloEnA() {
        LinkedList<Character> resultado = Conjuntos.interseccion(A, B);
        assertFalse(resultado.contains('g'));
        assertFalse(resultado.contains('o'));
        assertFalse(resultado.contains('b'));
    }

    @Test
    void interseccion_noDebeTenerDuplicados() {
        LinkedList<Character> resultado = Conjuntos.interseccion(A, B);
        // Resultado esperado: {a, t, c} = 3 elementos
        assertEquals(3, resultado.size());
    }

    @Test
    void interseccion_conBVacio_debeRetornarVacio() {
        LinkedList<Character> vacio = new LinkedList<>();
        LinkedList<Character> resultado = Conjuntos.interseccion(A, vacio);
        assertTrue(resultado.isEmpty());
    }

    @Test
    void interseccion_sinElementosEnComun_debeRetornarVacio() {
        LinkedList<Character> X = Conjuntos.cargarDesdeString("xy");
        LinkedList<Character> Y = Conjuntos.cargarDesdeString("zw");
        assertTrue(Conjuntos.interseccion(X, Y).isEmpty());
    }

    // --- Tests de diferencia ---

    @Test
    void diferencia_debeContenerElementosSoloEnA() {
        LinkedList<Character> resultado = Conjuntos.diferencia(A, B);
        assertTrue(resultado.contains('g'));
        assertTrue(resultado.contains('o'));
        assertTrue(resultado.contains('b'));
    }

    @Test
    void diferencia_noDebeContenerElementosQueEstanEnB() {
        LinkedList<Character> resultado = Conjuntos.diferencia(A, B);
        assertFalse(resultado.contains('a'));
        assertFalse(resultado.contains('t'));
        assertFalse(resultado.contains('c'));
    }

    @Test
    void diferencia_noDebeTenerDuplicados() {
        LinkedList<Character> resultado = Conjuntos.diferencia(A, B);
        // Resultado esperado: {g, o, b} = 3 elementos
        assertEquals(3, resultado.size());
    }

    @Test
    void diferencia_conBVacio_debeRetornarElementosUnicosDeA() {
        LinkedList<Character> vacio = new LinkedList<>();
        LinkedList<Character> resultado = Conjuntos.diferencia(A, vacio);
        // A sin duplicados: g, a, t, c, o, b = 6 elementos
        assertEquals(6, resultado.size());
    }

    @Test
    void diferencia_conMismosConjuntos_debeRetornarVacio() {
        LinkedList<Character> resultado = Conjuntos.diferencia(A, A);
        assertTrue(resultado.isEmpty());
    }
}