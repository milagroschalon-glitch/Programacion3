import java.util.Scanner;

public class Ejercicio6 {
    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("cantidad de triangulos por ingresar");
        int n = sc.nextInt();
        int equi = 0, iso = 0, esca = 0;

        for (int i = 1; i <= n; i++) {
            System.out.println("ingrese el valor de lado A");
            double A = sc.nextDouble();
            System.out.println("ingrese el valor de lado B");
            double B = sc.nextDouble();
            System.out.println("ingrese el valor de lado C");
            double C = sc.nextDouble();

            if (A == B && B == C) {
                System.out.println("el triangulo es equilatero");
                equi++;
            } else if (A == B && A == C && B == C) {
                System.out.println("el triangulo es isosceles");
                iso++;
            } else {
                System.out.println("el triangulo es escaleno");
                esca++;
            }
            System.out.println("total de triangulos");
            System.out.println(" Equilateros:" + equi);

            {

            }
            System.out.println("Isosceles:" + iso);
            System.out.println("Escaleno:" + esca);

            if (equi <= iso && equi <= esca) {
                System.out.println("el tipo de triangulo con menor cantidad es el: Equilatero");
            } else if (iso <= esca) {
                System.out.println("el tipo de triangulo con menor cantidad es el: Isosceles");
            } else {
                System.out.println("el tipo de triangulo con menor cantidad es el: Escaleno");
            }
        }
    }    }
