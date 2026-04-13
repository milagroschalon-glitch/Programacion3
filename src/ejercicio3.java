import java.util.Scanner;

public class ejercicio3{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("ingrese un número de hasta dos digitos (1 al 99)");
        double num = sc.nextDouble();

        if (num >=1 && num <=9){
            System.out.println("el número esw de un digito");

        }else if (num >=10 && num <=99){
            System.out.println("el número es de dos digitos");

        }else
        System.out.println("numero fuera de rango");

    }




}


