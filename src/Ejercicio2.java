import java.util.Scanner;

public class Ejercicio2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("ingrese nota del primer parcial");
        double primerparcial= sc.nextDouble();
        System.out.println("ingrese nota del segundo parcial");
        double segundoparcial= sc.nextDouble();
        System.out.println("ingrese nota del tercer parcial");
        double tercerparcial= sc.nextDouble();

        double promedio= (primerparcial+segundoparcial+tercerparcial)/3;
        System.out.println("su promedion es de" + promedio);
        if (promedio<8){
            System.out.println("No logró promocionar la materia");}
        else if (promedio>8){
            System.out.println("Materia promocionada");

        }
    }
}

