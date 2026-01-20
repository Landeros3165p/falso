import java.util.Scanner;
// Autor mateo lander bustamante rosales este codigo dice si es par e ipar un numero
public class falso{
    public static void main(String[] args){
       // modulo
       Scanner sc = new Scanner(System.in);

       System.out.println("ingresa un numero");
       int numero = sc.nextInt();


        // agregamos la condicion if else
       if (numero %2 == 1 )
       {
        System.out.println("tu numero es par");}
       else
       {
        System.out.println("tu numero es impar");
       }
        }
}