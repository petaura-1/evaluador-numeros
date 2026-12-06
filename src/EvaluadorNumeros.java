public class EvaluadorNumeros {

    // Verifica si un número es par
    public boolean esPar(int numero) {
        return numero % 2 == 0;
    }

    // Determina si es positivo, negativo o cero
    public String determinarSigno(int numero) {
        if (numero > 0) {
            return "positivo";
        } else if (numero < 0) {
            return "negativo";
        } else {
            return "cero";
        }
    }

    // Verifica si un número es múltiplo de otro
    public boolean esMultiplo(int numero, int divisor) {
        if (divisor == 0) {
            return false;
        }

        return numero % divisor == 0;
    }

    // Clasifica el número según su rango
    public String clasificarRango(int numero) {
        if (numero < 0) {
            return "menor que 0";
        } else if (numero <= 100) {
            return "entre 0 y 100";
        } else if (numero <= 500) {
            return "entre 101 y 500";
        } else if (numero <= 1000) {
            return "entre 501 y 1000";
        } else {
            return "mayor a 1000";
        }
    }
}