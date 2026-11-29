/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practicapilas;

/**
 *
 * esta clase representa un nodo de la pila
 * aqui almacena un dato entero y la referencia al siguiente nodo
 * @author Lander Javier Serna Hernandez 4,A
 */
public class Nodo {
    private int dato;
    private Nodo sig;
    /**
     * constructor de la clase nodo
     * @param dato valor que almacenara el nodo
     */
    public Nodo(int dato){
        this.dato= dato;
        sig= null;
    }
    /**
     * aqui obtengo el dato alamacena el nodo 
     * @return  dato del nodo
     */
    public int getDato(){
        return dato;
    }
    /**
     * aqui modifico el dato almacenado en el nodo.
     * @param dato nuevo valor del nodo
     */
    public void setDato(int dato){
        this.dato=dato;
        
    }
     /**
     * aqui obtengo la referencia al siguiente nodo.
     * @return siguiente nodo
     */
    public Nodo getSig(){
        return sig;
    }
    /**
     * aqui la pongo lareferencia al siguiente nodo.
     * @param siguiente nodo que se enlazara
     */
    public void setSig(Nodo siguiente){
        sig= siguiente;
        
    }
    
}
