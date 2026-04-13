import java.util.Scanner;

public class Ejercicio4 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("ingrese el dia");
        int dia = sc.nextInt();
        System.out.println("ingrese el mes (1-12");
        int mes = sc.nextInt();
        System.out.println("ingrese el año");
        int año = sc.nextInt();

        if (mes>=1 && mes<=3){
            System.out.println("la fecha corresponde al primer trimestre del año");
        }
        else if (mes>=4 && mes<=6){
            System.out.println("la fecha corresponde al segundo trimestre del año");
        }
        else if (mes>=7 && mes<=9){
            System.out.println("la fecha corresponde al tercer trimestre del año");
        } else if (mes>=10 && mes<=12){
            System.out.println("la fecha corresponde al cuarto trimestre del año");
        }
        else{
            System.out.println("el mes no es valido, por favor ingrese el número nuevamente");
        }
    }

}
