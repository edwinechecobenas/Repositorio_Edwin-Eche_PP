
package proyectoparcial;

import java.util.Scanner;
public class ProyectoParcial {

  
    public static void main(String[] args) {
        
        //Declarando variables
       String Empleado;
       double tarifaH,S_bruto,Desc_onp,S_Neto,horasT;       
       //Ingreso de Datos
       Scanner lectura =new Scanner(System.in);
       System.out.print("Ingrese Nombre del empleado: ");
       Empleado =lectura.next();
       System.out.print("Ingrese Tarifa horas: ");
       tarifaH =lectura.nextDouble();
       System.out.print("Ingrese Horas Trabajadas: ");
       horasT =lectura.nextDouble();
       //Operaciones
       S_bruto=horasT*tarifaH;
       Desc_onp=S_bruto*0.13;
       S_Neto =S_bruto-Desc_onp; 
       // Salida       
       System.out.println("El Sueldo Bruto es: " + S_bruto);
       System.out.println("El Descuento de ONP es: " + Desc_onp);
       System.out.println("El Sueldo Neto es: " + S_Neto);
    }
    
}
