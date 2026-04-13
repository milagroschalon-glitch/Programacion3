import java.util.Scanner;
public class Ejercicio5 {
    public static void main (String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.println("ingrese el valor de X");
        double X = sc.nextDouble();
        System.out.println("ingrese el valor de y");
        double Y = sc.nextDouble();

        if (X>0 && Y>0){
            System.out.println("pertenece al primer cuadrante");
        }
        else if (X<0 && Y>0){
            System.out.println("pertenece al segundo cuadrante");
        }
        else if (X<0 && Y<0){
            System.out.println("pertenece al tercer cuadrante");
        }
        else if (X>0 && Y<0){
            System.out.println("pertenece al cuarto cuadrante");

        }


    }
}
