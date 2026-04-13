import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introdice la primera nota:");
        double nota1 = sc.nextDouble();
        System.out.println("Introduce la segunda nota:");
        double nota2 = sc.nextDouble();
        double promedio = (nota1+nota2)/2;

        if (promedio<4) {
            System.out.println("desaprobado");
        }else if ( promedio == 10 ){
            System.out.println("Alumno sobresaliente");
        }else if (promedio>=4){
            System.out.println("Aprobado");

        }
    }
}                       