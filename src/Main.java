import java.util.Scanner;
public class Main {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        //VARIABLES
        double a;
        double b;
        int opcion;
        double resultado;
        String salida;

        /*System.out.println("----SISTEMA DE CALCULADORA----");

        System.out.print("ingrese su primer numero: ");
        a = entrada.nextDouble();

        System.out.print("Ingrese su segundo numero: ");
        b = entrada.nextDouble();*/

        do {
            System.out.println("----SISTEMA DE CALCULADORA----");
            System.out.println("1. Suma");
            System.out.println("2. Resta ");
            System.out.println("3. Multiplicacion");
            System.out.println("4. Divicion");
            System.out.print("Elija una opcion: ");
            opcion = entrada.nextInt();

            System.out.print("ingrese su primer numero: ");
            a = entrada.nextDouble();

            System.out.print("Ingrese su segundo numero: ");
            b = entrada.nextDouble();
            entrada.nextLine();

            switch (opcion){
                case 1:
                    resultado = suma(a,b);
                    System.out.println("Este es el resultado de su operaciones: " + resultado);
                    break;
                case 2:
                    resultado = resta(a,b);
                    System.out.println("Este es el resultado de su operaciones: " + resultado);
                    break;
                case 3:
                    resultado = multiplicacion(a,b);
                    System.out.println("Este es el resultado de su operaciones: " + resultado);
                    break;
                case 4:
                    resultado = divicion(a,b);
                    if (b == 0){
                        System.out.println("No se puede hacer la divicion por que añadio el numero 0");
                    }else {
                        System.out.println("Este es el resultado de su operaciones: " + resultado);
                    }
                    break;
                default:
                    System.out.println("Ingrese una opcion valida, por favor vuelva a intentarlo. ");
            }

            System.out.println("¿Desea salir de la calculadora ? (s/n)");
            salida = entrada.nextLine();




        }while (!salida.equalsIgnoreCase("s"));{
            System.out.println("Saliendo del sistema. ");
        }



    }

    public static double suma(double a, double b){
        return a+b;
    }

    public static double resta(double a, double b){
        return a - b;
    }

    public static double multiplicacion(double a, double b){
        return a * b;
    }

    public static double divicion(double a, double b){
        return a / b;
    }

}