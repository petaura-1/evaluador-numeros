
import java.util.Scanner;

public class EvaluadorNumerosCli {

    private Scanner entrada = new Scanner(System.in);
    private EvaluadorNumeros evaluador = new EvaluadorNumeros();

    public void iniciar() {

        int opcion;

        do {
            System.out.println("\n================================");
            System.out.println("       EVALUADOR DE NUMEROS");
            System.out.println("================================");
            System.out.println("1. Verificar si es par o impar");
            System.out.println("2. Verificar el signo del numero");
            System.out.println("3. Verificar si es multiplo");
            System.out.println("4. Clasificar por rango");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opcion: ");

            opcion = entrada.nextInt();

            switch (opcion) {

                case 1:
                    verificarPar();
                    break;

                case 2:
                    verificarSigno();
                    break;

                case 3:
                    verificarMultiplo();
                    break;

                case 4:
                    clasificarNumero();
                    break;

                case 5:
                    System.out.println("Gracias por utilizar el programa.");
                    break;

                default:
                    System.out.println("Opcion no valida. Intente nuevamente.");
            }

        } while (opcion != 5);
    }

    private void verificarPar() {
        System.out.print("Ingrese un numero: ");
        int numero = entrada.nextInt();

        if (evaluador.esPar(numero)) {
            System.out.println("El numero " + numero + " es PAR.");
        } else {
            System.out.println("El numero " + numero + " es IMPAR.");
        }
    }

    private void verificarSigno() {
        System.out.print("Ingrese un numero: ");
        int numero = entrada.nextInt();

        System.out.println("El numero " + numero + " es "
                + evaluador.determinarSigno(numero) + ".");
    }

    private void verificarMultiplo() {
        System.out.print("Ingrese el primer numero: ");
        int numero = entrada.nextInt();

        System.out.print("Ingrese el segundo numero: ");
        int divisor = entrada.nextInt();

        if (divisor == 0) {
            System.out.println("No se puede verificar un multiplo usando cero como divisor.");
        } else if (evaluador.esMultiplo(numero, divisor)) {
            System.out.println("El numero " + numero + " SI es multiplo de " + divisor + ".");
        } else {
            System.out.println("El numero " + numero + " NO es multiplo de " + divisor + ".");
        }
    }

    private void clasificarNumero() {
        System.out.print("Ingrese un numero: ");
        int numero = entrada.nextInt();

        System.out.println("El numero " + numero + " pertenece al rango: "
                + evaluador.clasificarRango(numero) + ".");
    }
}
