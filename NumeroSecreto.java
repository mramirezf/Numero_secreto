import java.util.Random;
import java.util.Scanner;

public class NumeroSecreto {
    public static void main (String[] args){
        Scanner teclado = new Scanner(System.in);
        int numeroAleatorio= new Random().nextInt(100);
        System.out.println("Bienvenidos al gran juego del numero Secreto");
        int contador=0;
        int numero=-1;

        while (contador<5){
            if (numero!=numeroAleatorio){
                System.out.println("Adivina el numero: ");
                numero=teclado.nextInt();
                }
            if (numero==numeroAleatorio){
                System.out.println("Acertaste");
                break;
            }
            else if(numero<numeroAleatorio){
                System.out.println("El numero secreto es mayor");
            } else{
                System.out.println("El numero secreto es menor");
            }
            contador++;

        }
        if(contador==5&&numero!=numeroAleatorio){
            System.out.println("Se acabaron los intentos, el numero secreto era: "+numeroAleatorio);
        }
        teclado.close();

    }




}
