package pilas;

/**
 *
 * @author diegu
 * @param <T>
 */
public class pila<T> {
private Nodo<T> cima;
private int size;
    
private static class Nodo<T>{

private final T dato;
private Nodo<T> siguiente = null;


public Nodo(T dato){
        this.dato = dato;
        this.siguiente = siguiente;

    }
}
    
public pila(){
    this.cima = null;
    this.size = 0;
    }

public void push(T dato){
Nodo<T> nuevo = new Nodo<>(dato);
nuevo.siguiente = cima;
cima = nuevo;
size++;
    }

public T pop(){
if(cima == null){
    System.out.println("La pila esta a");
   return null;
    }

T dato = cima.dato;
cima = cima.siguiente;
size--;
return dato;
    }

public T peek(){
if(cima ==null){
    System.out.println("La pila esta vacia");
    return null;
    }

return cima.dato;
    }

public boolean empty(){
return cima == null;
    }
}
