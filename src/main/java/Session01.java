/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

/**
 *
 * @author adrian_pc
 */
import java.util.Scanner;
import modelo.Operacion;

public class Session01 {

    public static void main(String[] args) {
        
        Scanner teclado = new Scanner(System.in);
        Operacion operacion = new Operacion();
        
        System.out.println("Ingrese un primer valor: ");
        int numero = teclado.nextInt();
        operacion.setOperador1(numero);
        
        System.out.println("Ingrese un segundo valor: ");
        numero = teclado.nextInt();
        operacion.setOperador2(numero);
        
        System.out.println("La suma es " + operacion.sumar());
        System.out.println("La resta es " + operacion.restar());
        System.out.println("La multiplicacion es " + operacion.multiplicar());
        System.out.println("La division es " + operacion.dividir());
        
    }
}
