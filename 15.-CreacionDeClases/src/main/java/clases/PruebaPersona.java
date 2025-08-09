
package clases;


public class PruebaPersona {
    public static void main(String[] args) {
 
        //Creacion del primer objeto de tipo Persona
        Persona persona1 = new Persona();

        //Accedo a los atributos de la clase Persona por medio del objeto creado: persona1
        //Asigno la cadena juan y la cadena perez a los atributos correspondientes.
        persona1.nombre = "Juan";
        persona1.apellido = "Perez";

        //Invoco el metodo desde el objeto persona1 e imprimira el contenido de nombre y apellido
        persona1.desplegarInformacionDePersona();

        //Creacion del segundo objeto de tipo Persona
        Persona persona2 = new Persona();

        /*
      Se manda a imprimir el objeto persona1 y objeto persona2,
      en este caso se imprima la direccion de memoria de ambos objetos.
         */
        System.out.println("persona 1 = " + persona1);
        System.out.println("persona 2 = " + persona2);

        //Invoco el metodo ahora desde el objeto persona2 e imprira el contenido de nombre y apellido
        persona2.desplegarInformacionDePersona();

        /*
     Como se pudo observar al imprimir los atributos del objeto persona2, fueron nulos
     esto se debe a que los objetos tienen su propia informacion.
         */
        //Accedo a los atributos de la clase Persona2 por medio del objeto creado: persona2
        //Asigno la cadena karla y la cadena lara a los atributos correspondientes
        persona2.nombre = "Karla";
        persona2.apellido = "Lara";
        
        //invoco nuevamente el metodo desplegarInformacion y ahora ya tiene los valores asignados
        persona2.desplegarInformacionDePersona();

    }
    
    
   
}
