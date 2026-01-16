import java.util.HashSet;
import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.Set;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //Creamos un hashset para este programa
        Set<String> email = new HashSet<>();
        int opcion;
        String nombreemail;
        try {
            //Creamos un menu interactivo con un do while
            do {
                System.out.println("---------------------------------------");
                System.out.println("1-Registrar email nuevo");
                System.out.println("2-Mostrar todos los emails registrados");
                System.out.println("3-Comprobar si un email está registrado");
                System.out.println("---------------------------------------");
                opcion = sc.nextInt();
                sc.nextLine();

//Creamos el switch
                switch (opcion) {
                    case 1:
                        System.out.println("Ingresa el email");
                        nombreemail = sc.nextLine();
                        if (email.contains(nombreemail)) {
                            System.out.println("El email ya esta registrado hazlo con otro");
                        } else {
                            email.add(nombreemail);
                            System.out.println("Email " + nombreemail + " ha sido registrado");
                            break;
                        }

//Esto muestrar todos los emails registrados
                    case 2:
                        for (String emails : email) {
                            System.out.println(emails);
                        }
                        break;
                    //Esto comprueba si existe el email o no
                    case 3:
                        System.out.println("¿Que email quieres comprobar si esta registrado?");
                        nombreemail = sc.nextLine();
                        if (email.contains(nombreemail)) {
                            System.out.println("El email esta registrado");
                        } else {
                            System.out.println("El email no esta registrado");
                            break;
                        }
                        //Esto hace que salga del bucle y se termine el programa
                    case 0: {
                        break;
                    }
                    //Esto por si se introduce un numero no valido
                    default:
                        System.out.println("Usa una opcion valida");

                }
            } while (opcion != 0);

        } catch (InputMismatchException e) {
            System.out.println("El texto que has escrito no es valido");

        }
    }
}
