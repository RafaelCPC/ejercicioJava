package ejercicioJava;


import java.util.InputMismatchException;
import java.util.Scanner;

public class ejemplo {

    public static void main(String[] args) {
     
        double res = 99; // si no lo inicializamos da error.
        Scanner entrada = new Scanner(System.in);
        
        // Como el exception no repite código podemos utilizar un bucle para que se repita  hasta obtener el resultado correcto
        int nume = 0;
        boolean salir = false;
        do{
        try {
            System.out.println("Introduce numerador: ");
            nume = entrada.nextInt();
            salir = true; // como el error sale en el nume no hace falta un condicional porque esta linea solo se ejecuta cuando no sale el error
            } catch (InputMismatchException e) {
                System.out.println("No se permiten letras");
                // limpio el buffer
                entrada.nextLine();
            }
        } while (!salir);
        System.out.println("El numero es: " + nume);
        
     
        try{
            
            System.out.println("Introduce numerador: ");
            int numes = entrada.nextInt();
            System.out.println("Introduce denominador: ");
            int deno = entrada.nextInt();
            res=numes/deno;
            System.out.println("Calculando..."); // si hay un error esta linea no se ejecuta. Como hemos inicializado el res en un error nos da ese valor.
        
        } catch (ArithmeticException fallo1) {
            System.out.println("Division por 0" + fallo1.getMessage()); // nos va a dar error si dividimos por 0
        } catch (InputMismatchException fallo2) {
            System.out.println("No es un numero, retrasado" + fallo2.toString()); // el toString nos da parte del mensaje de error
        } finally {
            System.out.println("Esto sale siempre, aunque haya error");
            entrada.close(); // Tengamos fallo o no es importante cerrar todo los flujos que tengamos abiertos
        }
        
        System.out.println("Resultado: " + res); // esto no va a explotar
    }
}