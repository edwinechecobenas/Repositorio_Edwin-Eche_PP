
package proyectoparcial;

import java.util.Scanner;
public class ProyectoParcial {

  
    public static void main(String[] args) {
        
        //Declarando variables
       String Trabajador;
       double H_tarifa,Sueldo_B,ONP,Sueldo_N,Total_H;       
       //Ingreso de Datos
       Scanner lectura =new Scanner(System.in);
       System.out.print("Ingrese Nombre del empleado: ");
       Trabajador =lectura.next();
       System.out.print("Ingrese Tarifa horas: ");
       H_tarifa =lectura.nextDouble();
       System.out.print("Ingrese Horas Trabajadas: ");
       Total_H =lectura.nextDouble();
       //Operaciones
       Sueldo_B=Total_H*H_tarifa;
       ONP=Sueldo_B*0.13;
       Sueldo_N=Sueldo_B-ONP; 
       // Salida       
       System.out.println("El Sueldo Bruto es: " + Sueldo_B);
       System.out.println("El Descuento de ONP es: " + ONP);
       System.out.println("El Sueldo Neto es: " + Sueldo_N);
    }
    
}
