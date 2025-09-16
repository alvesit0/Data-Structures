package p2Grafos;

import java.text.DecimalFormat;

/**
 * @author Adrián Alves Morales (UO284288)
 * @version 2024-25
 */
public abstract class GraphAbstract<T> {
	protected T[] nodes; // array de nodos
	protected boolean[][] edges; // matriz de aristas
	protected double[][] weights; // matriz de pesos
	protected int size; // numero de elementos en un momento dado
	
	protected double[][] A; // matriz A de Floyd de pesos mínimos 
	protected int[][] P; // matriz P de rutas de coste mínimo
	
	protected String dfResult; // resultado de calcular el recorrido en profundidad
	
	/**
	 * Retorna la matriz A de Floyd de pesos mínimos
	 * @return matriz A de Floyd de pesos mínimos
	 */
	public double[][] getFloydA() {
		return A;
	}

	/**
	 * Retorna la matriz P de Floyd de rutas de coste mínimo
	 * @return matriz P de Floyd de rutas de coste mínimo
	 */
	public int[][] getFloydP() {
		return P;
	}
	
	/**
	 * Retorna el resultado de calcular el recorrido en profundidad
	 * @return string con el recorrido en profundidad
	 */
	public String getDFResult() {
		return dfResult;
	}

	/**
	 * @param tam Numero maximo de nodos del grafo
	 */
	@SuppressWarnings("unchecked")
	public GraphAbstract(int tam) {
		nodes = (T[]) new Object[tam];
		size = 0;
	}

	/**
	 * @return Devuelve un String con la informacion del grafo (incluyendo matrices
	 *         de Floyd)
	 */
	public String toString() {
		DecimalFormat df = new DecimalFormat("#.##");
		String cadena = "";

		cadena += "NODES\n";
		for (int i = 0; i < size; i++) {
			cadena += nodes[i].toString() + "\t";
		}
		cadena += "\n\nEDGES\n";
		for (int i = 0; i < size; i++) {
			for (int j = 0; j < size; j++) {
				if (edges[i][j])
					cadena += "T\t";
				else
					cadena += "F\t";
			}
			cadena += "\n";
		}
		cadena += "\nWEIGHTS\n";
		for (int i = 0; i < size; i++) {
			for (int j = 0; j < size; j++) {

				cadena += (edges[i][j] ? df.format(weights[i][j]) : "-") + "\t";
			}
			cadena += "\n";
		}

		return cadena;
	}

}
