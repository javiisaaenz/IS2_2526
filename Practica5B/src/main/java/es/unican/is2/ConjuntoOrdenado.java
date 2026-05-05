package es.unican.is2;

import java.util.ArrayList;
import java.util.List;

import es.unican.is2.adt.IConjuntoOrdenado;
/**
 * Clase que implementa el ADT ListaOrdenada
 */
public class ConjuntoOrdenado<E extends Comparable<E>> implements IConjuntoOrdenado<E> {

	private final List<E> lista = new ArrayList();

        @Override
	public E get(int indice) {
		return lista.get(indice);
	}

        @Override
	public boolean add(E elemento) {
		int indice = 0;
		if (elemento==null)
			throw new NullPointerException();
		// Comprobar duplicados
		for (E e : lista) {
			if (e.compareTo(elemento) == 0)
				return false;
		}
		//Orden ascendente
		if (!lista.isEmpty()) {
			while (indice < lista.size() && elemento.compareTo(lista.get(indice)) > 0) {
				indice++;
			}
		}
		
		lista.add(indice, elemento);
		return true;
	}

        @Override
	public E remove(int indice) {
		E borrado = lista.remove(indice);
		return borrado;
	}

        @Override
	public int size() {
		return lista.size();
	}

        @Override
	public void clear() {
		lista.clear();
	}

}
