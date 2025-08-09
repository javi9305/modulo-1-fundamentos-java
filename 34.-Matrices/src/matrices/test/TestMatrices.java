
package matrices.test;

import matrices.domain.Persona;


public class TestMatrices {
   public static void main(String[] args) {
        int edades[][] = new int[3][2];
        System.out.println("edades = " + edades);
        
        
        //modicar elementos
        edades[0][0] = 5;
        edades[0][1] = 7;
        edades[1][0] = 8;
        edades[1][1] = 4;
        
        System.out.println("edades 0-0  = " + edades[0][0] );
        System.out.println("edades 0-1  = " + edades[0][1] );
        
        
        for (int ren = 0; ren < edades.length; ren++) {
            for (int col = 0; col < edades[ren].length; col++) {
                System.out.println("edades "+ ren + "-" + col + ":" + edades[ren][col]);
            }
        }
        
        
        String frutas [][] = {{"Naranja","Limon"},{"Fresa","Zarzamora"}};
        
       imprimir(frutas);
        
        
        Persona personas [][] = new Persona[2][3];
        personas[0][1] = new Persona("Juan");
        personas[0][1] = new Persona("Karla");
        imprimir(personas);
        
    }
  //recibe como argumento un objeto de tipo object para imprimir objetos de tipo Peronsa y String
    public static void imprimir(Object matriz[][]){
    
      for (int ren = 0; ren <matriz.length; ren++){
            for (int col = 0; col < matriz[ren].length; col++) {
                System.out.println("frutas "+ ren + "-" + col + ":" + matriz[ren][col] );
            }
        }
    
    }  
}
