package p3Arboles;

/**
 * Clase que implementa un Montículo Binario de Mínimos.
 * @author Adrián Alves Morales - UO284288
 * @version 2024-25 distribuible
 */
public class EDBinaryHeap<T extends Comparable<T>> implements EDPriorityQueue<T> {
	protected T[] elementos;
	protected int numElementos;

	@SuppressWarnings("unchecked")
	public EDBinaryHeap(int numMaxElementos) {
		elementos = (T[]) new Comparable[numMaxElementos];
	}

	@Override
	public boolean add(T info) {
		if (info == null)
			throw new NullPointerException("Element to insert is null.");
		if (numElementos >= elementos.length)
			return false;

		elementos[numElementos] = info;
		numElementos++;
		filtradoAscendente(numElementos - 1);
		return true;
	}

	@Override
	public T poll() {
		if (numElementos == 0)
			return null;

		T res = this.elementos[0];
		elementos[0] = elementos[numElementos - 1];
		numElementos--;
		filtradoDescendente(0);
		return res;
	}

	@Override
	public boolean remove(T info) {
		if (info == null)
			throw new NullPointerException("Element to remove is null.");
		// Buscamos la posicion del elemento
		int position = getPosition(info);
		if (position == -1)
			return false;

		T lastElement = elementos[numElementos - 1];
		elementos[position] = lastElement;
		numElementos--;

		// Si el valor del ultimo elemento es menor que el original: fAscendente
		if (lastElement.compareTo(info) < 0)
			filtradoAscendente(position);
		// Si el valor del ultimo elemento es mayor que el original: fDescendente
		if (lastElement.compareTo(info) > 0)
			filtradoDescendente(position);

		return true;
	}

	/**
	 * Retorna la posición de un nodo dado, o -1 si no existe
	 * @param info nodo a examinar
	 * @return posición del nodo en el montículo
	 */
	private int getPosition(T info) {
		for (int i = 0; i < numElementos; i++)
			if (elementos[i] != null && elementos[i].equals(info))
				return i;
		return -1;
	}

	@Override
	public boolean isEmpty() {
		return numElementos == 0;
	}

	@Override
	public void clear() {
		for (int i = 0; i < numElementos; i++)
			elementos[i] = null;
		numElementos = 0;
	}

	/**
	 * Devuelve una cadena con la informacion de los elementos que contiene el
	 * monticulo en forma visible (recomendado inorden-derecha-izquierda tabulado)
	 */
	public String toString() {
		// Por ejemplo el arbol tumbado...
		StringBuilder cadena = new StringBuilder();
		cadena.append(inOrdenDerechaTabulado(0, 0));
		return cadena.toString();
	}

	// el arbol que empieza en indice p tumbado con esp tabulaciones...
	private String inOrdenDerechaTabulado(int p, int esp) {
		String cadena = "";
		if (p < numElementos) {
			int izq = Math.abs(2 * p + 1);
			int der = Math.abs(2 * p + 2);
			cadena += inOrdenDerechaTabulado(der, esp + 1);
			for (int i = 0; i < esp; i++)
				cadena += "\t";
			cadena += elementos[p] + "\n";
			cadena += inOrdenDerechaTabulado(izq, esp + 1);
		}
		return cadena;
	}

	/**
	 * Realiza un filtrado ascendente para restaurar las propiedades del heap
     * tras una inserción.
     * 
     * @param index el índice del elemento que requiere filtrado ascendente.
	 */
	protected void filtradoAscendente(int index) {
		int currentIndex = index;
		while (currentIndex > 0) {
			int parentIndex = (currentIndex - 1) / 2;

			if (elementos[currentIndex].compareTo(elementos[parentIndex]) >= 0)
				break;

			T temp = elementos[currentIndex];
			elementos[currentIndex] = elementos[parentIndex];
			elementos[parentIndex] = temp;

			currentIndex = parentIndex;
		}
	}

	/**
	 * Realiza un filtrado descendente para restaurar las propiedades del heap
     * tras una eliminación.
     * 
     * @param index el índice del elemento que requiere filtrado descendente.
	 */
	protected void filtradoDescendente(int index) {
		int currentIndex = index;
		while (numElementos > 0) {
			int hijoIzq = 2 * currentIndex + 1;
			int hijoDer = 2 * currentIndex + 2;
			int minimo = currentIndex;

			// Si el izquierdo no es el último elemento y el izquierdo es menor
			// que el nodo mínimo
			if (hijoIzq < numElementos && elementos[hijoIzq].compareTo(elementos[minimo]) < 0)
				minimo = hijoIzq; // El hijo izquierdo es menor que el actual

			// Si el derecho no es el último elemento y el derecho es menor
			// que el nodo mínimo
			if (hijoDer < numElementos) {
				int comparisonDer = elementos[hijoDer].compareTo(elementos[minimo]);

				if (comparisonDer < 0)
					minimo = hijoDer;
				else if (comparisonDer == 0 && minimo == currentIndex)
					minimo = hijoIzq;
			}

			if (minimo == currentIndex || elementos[currentIndex].compareTo(elementos[minimo]) == 0)
				break;

			T temp = elementos[currentIndex];
			elementos[currentIndex] = elementos[minimo];
			elementos[minimo] = temp;

			currentIndex = minimo;
		}
	}
}
