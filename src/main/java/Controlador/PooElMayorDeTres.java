/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package Controlador;

/**
 *
 * @author cris
 */
import Modelo.NumeroModelo;
import Vista.Vista;

public class PooElMayorDeTres {
    public static void main(String[] args) {
        // Instanciar
        NumeroModelo modelo = new NumeroModelo();
        Vista vista = new Vista();
      
        int n1 = vista.pedirNumero("primer");
        int n2 = vista.pedirNumero("segundo");
        int n3 = vista.pedirNumero("tercero");
      
        // Ejecutamos la lógica del negocio
        modelo.setNumero1(n1);
        modelo.setNumero2(n2);
        modelo.setNumero3(n3);
      
        int resultado = modelo.calcularMayor();
        vista.mostrarResultado(resultado);
        
        // Lo nuevo que es el verificar iguales y mostrar el mensaje
        String mensajeIguales = modelo.verificarIguales();
        vista.mostrarVerificacionIguales(mensajeIguales);
    }
}
