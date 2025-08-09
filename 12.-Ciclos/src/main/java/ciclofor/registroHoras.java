
package ciclofor;

import java.util.Scanner;


public class registroHoras {
    public static void main(String[] args) {
        int horas;
        int totalHoras = 0;
        double sueldoTrabajador;
        Scanner consola = new Scanner(System.in);
        System.out.println("Introduce el sueldo del trabajador por hora");
        sueldoTrabajador = consola.nextDouble();
        
        for (int i = 0; i < 6; i++) {
             System.out.println("Introducir las horas trabajadas del dia: " + i);
              horas = consola.nextInt();
            totalHoras = totalHoras + horas;
        }
        System.out.println("el sueldo semanal por " + totalHoras + " es: " + (totalHoras*sueldoTrabajador));
    }
}
