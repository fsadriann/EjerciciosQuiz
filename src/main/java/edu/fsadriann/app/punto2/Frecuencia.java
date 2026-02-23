package edu.fsadriann.app.punto2;

public class Frecuencia {
    public int numero;
    public int conteo;

    public Frecuencia(int numero, int conteo) {
        this.numero = numero;
        this.conteo = conteo;
    }

    @Override
    public String toString() {
        return numero + " aparece " + conteo + " veces";
    }
}