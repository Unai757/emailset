import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Set<String> email = new HashSet<>();
        int opcion;
        String nombreemail;
        do {
            System.out.println("---------------------------------------");
            System.out.println("1-Registrar email nuevo");
            System.out.println("2-Mostrar todos los emails registrados");
            System.out.println("3-Comprobar si un email está registrado");
            System.out.println("---------------------------------------");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    System.out.println("Ingresa el email");
                    nombreemail = sc.nextLine();
                    if(email.contains(nombreemail)){
                        System.out.println("El email ya esta registrado hazlo con otro");
                    }else {
                        email.add(nombreemail);
                        System.out.println("Email "+ nombreemail+" ha sido registrado");
                        break;
                    }


                case 2:
                    for (String emails : email) {
                        System.out.println(emails);
                    }
                    break;
                case 3:
                    System.out.println("¿Que email quieres comprobar si esta registrado?");
                    nombreemail = sc.nextLine();
                    if(email.contains(nombreemail)){
                        System.out.println("El email esta registrado");
                    }else {
                        System.out.println("El email no esta registrado");
                        break;
                    }
                case 0:{
                    break;
                }

            }
        } while (opcion != 0);

    }
}
