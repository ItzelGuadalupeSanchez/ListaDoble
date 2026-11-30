/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package listadoble;

import java.util.Scanner;

// Clase nodo doble
class nodoD {

    int dato;
    nodoD anterior;
    nodoD siguiente;

    public nodoD(int dato) {
        this.dato = dato;
        anterior = null;
        siguiente = null;
    }
}

// Clase lista doblemente ligada
class listaDoble {

    private nodoD cabeza;
    private nodoD cola;
    private int tamanio;

    public listaDoble() {
        cabeza = null;
        cola = null;
        tamanio = 0;
    }

    // Verificar si la lista esta vacia
    public boolean estaVacia() {
        return cabeza == null;
    }

    // Obtener tamaño
    public int getTamanio() {
        return tamanio;
    }

    // Insertar al inicio
    public void insertarInicio(int dato) {
        nodoD nuevo = new nodoD(dato);

        if (estaVacia()) {
            cabeza = nuevo;
            cola = nuevo;
        } else {
            nuevo.siguiente = cabeza;
            cabeza.anterior = nuevo;
            cabeza = nuevo;
        }

        tamanio++;
    }

    // Insertar al final
    public void insertarFinal(int dato) {
        nodoD nuevo = new nodoD(dato);

        if (estaVacia()) {
            cabeza = nuevo;
            cola = nuevo;
        } else {
            cola.siguiente = nuevo;
            nuevo.anterior = cola;
            cola = nuevo;
        }

        tamanio++;
    }

    // Insertar en una posicion
    public void insertarEnPosicion(int pos, int dato) {

        if (pos < 0 || pos > tamanio) {
            System.out.println("Posicion fuera de rango");
            return;
        }

        if (pos == 0) {
            insertarInicio(dato);
            return;
        }

        if (pos == tamanio) {
            insertarFinal(dato);
            return;
        }

        nodoD nuevo = new nodoD(dato);
        nodoD actual = cabeza;

        for (int i = 0; i < pos; i++) {
            actual = actual.siguiente;
        }

        nuevo.anterior = actual.anterior;
        nuevo.siguiente = actual;
        actual.anterior.siguiente = nuevo;
        actual.anterior = nuevo;

        tamanio++;
    }

    // Eliminar el primer elemento
    public boolean eliminarPrimero() {

        if (estaVacia()) {
            return false;
        }

        if (cabeza == cola) {
            cabeza = null;
            cola = null;
        } else {
            cabeza = cabeza.siguiente;
            cabeza.anterior = null;
        }

        tamanio--;
        return true;
    }

    // Eliminar por valor
    public boolean eliminarPorValor(int x) {

        nodoD actual = cabeza;

        while (actual != null) {

            if (actual.dato == x) {

                if (actual == cabeza) {
                    return eliminarPrimero();
                }

                if (actual == cola) {
                    return eliminarUltimo();
                }

                actual.anterior.siguiente = actual.siguiente;
                actual.siguiente.anterior = actual.anterior;

                tamanio--;
                return true;
            }

            actual = actual.siguiente;
        }

        return false;
    }

    // Eliminar en una posicion
    public int eliminarEnPosicion(int pos) {

        if (pos < 0 || pos >= tamanio) {
            System.out.println("Posicion fuera de rango");
            return -1;
        }

        nodoD actual = cabeza;

        for (int i = 0; i < pos; i++) {
            actual = actual.siguiente;
        }

        int dato = actual.dato;

        if (actual == cabeza) {
            eliminarPrimero();
        } else if (actual == cola) {
            eliminarUltimo();
        } else {
            actual.anterior.siguiente = actual.siguiente;
            actual.siguiente.anterior = actual.anterior;
            tamanio--;
        }

        return dato;
    }

    // Eliminar el ultimo elemento
    public boolean eliminarUltimo() {

        if (estaVacia()) {
            return false;
        }

        if (cabeza == cola) {
            cabeza = null;
            cola = null;
        } else {
            cola = cola.anterior;
            cola.siguiente = null;
        }

        tamanio--;
        return true;
    }

    // Insertar de manera ordenada
    public void insertarOrdenado(int dato) {

        if (estaVacia() || dato <= cabeza.dato) {
            insertarInicio(dato);
            return;
        }

        if (dato >= cola.dato) {
            insertarFinal(dato);
            return;
        }

        nodoD actual = cabeza;
        int pos = 0;

        while (actual != null && actual.dato < dato) {
            actual = actual.siguiente;
            pos++;
        }

        insertarEnPosicion(pos, dato);
    }

    // Buscar un elemento
    public boolean buscar(int dato) {

        nodoD actual = cabeza;

        while (actual != null) {

            if (actual.dato == dato) {
                return true;
            }

            actual = actual.siguiente;
        }

        return false;
    }

    // Imprimir desde cabeza hasta cola
    public void imprimir() {

        nodoD actual = cabeza;

        System.out.print("Lista: ");

        while (actual != null) {
            System.out.print(actual.dato + " <-> ");
            actual = actual.siguiente;
        }

        System.out.println("null");
    }

    // Imprimir desde cola hasta cabeza
    public void imprimirInverso() {

        nodoD actual = cola;

        System.out.print("Lista inversa: ");

        while (actual != null) {
            System.out.print(actual.dato + " <-> ");
            actual = actual.anterior;
        }

        System.out.println("null");
    }
}

// Clase principal
public class Main {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        listaDoble lista = new listaDoble();

        int opcion;
        int dato;
        int pos;

        do {

            System.out.println("\n==============================");
            System.out.println("    LISTA DOBLEMENTE LIGADA");
            System.out.println("==============================");
            System.out.println("1. Insertar al inicio");
            System.out.println("2. Insertar al final");
            System.out.println("3. Insertar en posicion");
            System.out.println("4. Eliminar por valor");
            System.out.println("5. Eliminar en posicion");
            System.out.println("6. Eliminar ultimo");
            System.out.println("7. Insertar ordenado");
            System.out.println("8. Eliminar primero");
            System.out.println("9. Buscar elemento");
            System.out.println("10. Imprimir lista");
            System.out.println("11. Imprimir lista inversa");
            System.out.println("12. Mostrar tamaño");
            System.out.println("0. Salir");
            System.out.println("==============================");
            System.out.print("Selecciona una opcion: ");

            opcion = entrada.nextInt();

            switch (opcion) {

                case 1:
                    System.out.print("Ingresa el dato: ");
                    dato = entrada.nextInt();
                    lista.insertarInicio(dato);
                    lista.imprimir();
                    break;

                case 2:
                    System.out.print("Ingresa el dato: ");
                    dato = entrada.nextInt();
                    lista.insertarFinal(dato);
                    lista.imprimir();
                    break;

                case 3:
                    System.out.print("Ingresa la posicion: ");
                    pos = entrada.nextInt();
                    System.out.print("Ingresa el dato: ");
                    dato = entrada.nextInt();
                    lista.insertarEnPosicion(pos, dato);
                    lista.imprimir();
                    break;

                case 4:
                    System.out.print("Ingresa el valor: ");
                    dato = entrada.nextInt();

                    if (lista.eliminarPorValor(dato)) {
                        System.out.println("Elemento eliminado");
                    } else {
                        System.out.println("Elemento no encontrado");
                    }

                    lista.imprimir();
                    break;

                case 5:
                    System.out.print("Ingresa la posicion: ");
                    pos = entrada.nextInt();

                    if (pos >= 0 && pos < lista.getTamanio()) {
                        dato = lista.eliminarEnPosicion(pos);
                        System.out.println("Dato eliminado: " + dato);
                    } else {
                        System.out.println("Posicion fuera de rango");
                    }

                    lista.imprimir();
                    break;

                case 6:
                    if (lista.eliminarUltimo()) {
                        System.out.println("Ultimo elemento eliminado");
                    } else {
                        System.out.println("Lista vacia");
                    }

                    lista.imprimir();
                    break;

                case 7:
                    System.out.print("Ingresa el dato: ");
                    dato = entrada.nextInt();
                    lista.insertarOrdenado(dato);
                    lista.imprimir();
                    break;

                case 8:
                    if (lista.eliminarPrimero()) {
                        System.out.println("Primer elemento eliminado");
                    } else {
                        System.out.println("Lista vacia");
                    }

                    lista.imprimir();
                    break;

                case 9:
                    System.out.print("Ingresa el dato: ");
                    dato = entrada.nextInt();

                    if (lista.buscar(dato)) {
                        System.out.println("Elemento encontrado");
                    } else {
                        System.out.println("Elemento no encontrado");
                    }
                    break;

                case 10:
                    lista.imprimir();
                    break;

                case 11:
                    lista.imprimirInverso();
                    break;

                case 12:
                    System.out.println("Tamaño: " + lista.getTamanio());
                    break;

                case 0:
                    System.out.println("Fin del programa");
                    break;

                default:
                    System.out.println("Opcion incorrecta");
            }

        } while (opcion != 0);

        entrada.close();
    }
}