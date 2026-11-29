/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practicapilas;

/**
 * Clase que implementa la estructura de datos Pila.
 * Permite insertar, eliminar y consultar elementos
 * mediante el principio LIFO.
 * @author serna
 */
public class Pila {
    private Nodo tope;
    private int tamanio;
    /**
     * es el constructor de la clase Pila.
     * Inicializa la pila vacia.
     */
    public Pila(){
        tope= null;
        tamanio= 0;
    }
    /**
     * aqui inserto un nuevo elemento en la cima de la pila.
     *
     * @param valor dato que se desea insertar
     */
    public void push(int valor){
        Nodo nuevo= new Nodo(valor);
        nuevo.setSig(tope);
        tope= nuevo;
        tamanio++;   
    }
    /**
     * elimino y devuelvo el elemento que se encuentra en la cima.
     *
     * @return dato eliminado de la pila
     * @throws IllegalStateException si la pila esta vacia
     */
    public int pop(){
        if(isEmpty()){
            throw new IllegalStateException("la pila esta vacia");      
        }
        int valor = tope.getDato();
        tope= tope.getSig();
        tamanio--;
        return valor;
    }
     /**
     * aqui consult el elemento que se encuentra en la cima
     * sin eliminarlo.
     *
     * @return dato que se encuentra en la cima
     * @throws IllegalStateException si la pila esta vacia
     */
    public  int peek(){
        if(isEmpty()){
            throw new IllegalStateException("la pila esta vacia");
        }
        return tope.getDato();
    }
     /**
     * Comprueba si la pila esta vacia.
     *
     * @return true si esta vacia, false en caso contrario
     */
    public boolean isEmpty(){
        return tope== null;
    }
     /**
     * Obtiene la cantidad de elementos almacenados en la pila.
     *
     * @return tamanio actual de la pila
     */
    public int size(){
        return tamanio;
        
    }
}
