/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vista;

/**
 *
 * @author cris
 */
import java.util.Scanner;

public class Vista {
    private Scanner scanner;
   
    public Vista() {
        scanner = new Scanner(System.in);
    }
   
    // Metodo para pedir los números
    public int pedirNumero(String orden) {
        System.out.println("Ingresa el " + orden + " número: ");
        return scanner.nextInt();
    }
   
    // Metodo para mostrar el resultado del mayor
    public void mostrarResultado(int mayor) {
        System.out.println("<...........................>");
        System.out.println("El número mayor de los tres números es: " + mayor);
        System.out.println("<...........................>");
    }
    
    //  metodo para mostrar el mensaje de verificación de iguales
    public void mostrarVerificacionIguales(String mensaje) {
        System.out.println("<...........................>");
        System.out.println(mensaje);
        System.out.println("<...........................>");
    }
}