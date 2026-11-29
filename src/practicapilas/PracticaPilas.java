/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practicapilas;

/**
 *  Clase principal para realizar las pruebas
 * de funcionamiento de la estructura de datos Pila.
 *
 * @author serna
 */
public class PracticaPilas {

    /**
     *  Metodo principal que ejecuta las pruebas
     * de las operaciones de la pila.
     * @param args the command line arguments
     */
    public static void main(String[] args) {
     
        Pila pila = new Pila();
        System.out.println("Esta vacia: " + pila.isEmpty());
        System.out.println("\n2. Insertar elementos en la pila");
        pila.push(10);
        pila.push(20);
        pila.push(50);
        pila.push(90);
        pila.push(45);
        pila.push(70);
        pila.push(37);
        pila.push(19);
        pila.push(1);
        System.out.println("Tamanio: " + pila.size());
        System.out.println("\n Aqui consulto el dato de la cima");
        System.out.println("dato superior: " + pila.peek());
        System.out.println("\n4. elimina el dato superior");
        int eliminado = pila.pop();
        System.out.println("dato eliminado " + eliminado);
        System.out.println("uevo dato superior: " + pila.peek());
        System.out.println("el tamanio actual es: " + pila.size());
        System.out.println("\n elimina los elementos restantes");
        System.out.println("dato eliminado: " + pila.pop());
        System.out.println("dato eliminado: " + pila.pop());
        System.out.println("ato eliminado: " + pila.pop());
        System.out.println("dato eliminado: " + pila.pop());
        System.out.println("dato eliminado: " + pila.pop());
        System.out.println("dato eliminado: " + pila.pop());
        System.out.println("\n el estado final de la pila");
        System.out.println("Esta vacia la pila? : " + pila.isEmpty());
        System.out.println("tamanio de la pila es " + pila.size());
  
    }
    
}
