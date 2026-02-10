/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejerciopropueston17;

/**
 *
 * @author Catalina
 */
public class EjercioPropuestoN17 {

    public static void main(String[] args) {
        double radio=3;
     
        
        double longitud_circunferencia = CalculosCirculo.calcular_longitud_circunferencia(radio);
        double area_circulo = CalculosCirculo.calcular_area_circulo(radio);
        
        System.out.println("Longitud circunferencia " + longitud_circunferencia);
        System.out.println("Area circulo " + area_circulo);     
    }
    
}
