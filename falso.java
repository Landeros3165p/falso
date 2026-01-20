import java.util.Scanner;

public class falso{
    public static void main(String[] args){
       // modulo
       Scanner sc = new Scanner(System.in);

       System.out.println("ingresa un numero");
       int numero = sc.nextInt();


        
       if (numero %2 == 1 )
       {System.out.println("tu numero es par")
        ;}
       else
       {
        System.out.println("tu numero es impar");
       }
        }
}