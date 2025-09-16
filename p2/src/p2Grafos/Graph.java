package p2Grafos;

/**
 * @author Adri�n Alves Morales (UO284288)
 * @version 2024-25
 */
public class Graph<T> extends GraphAbstract<T> {

	/**
	 * @param dimension n�mero maximo de nodos del grafo
	 */
	public Graph(int dimension) {
		super(dimension);
		this.weights = new double[dimension][dimension];
		this.edges = new boolean[dimension][dimension];
//		this.A = new double[dimension][dimension];
//		this.P = new int[dimension][dimension];
	}

	/**
	 * Obtiene el indice de un nodo en el vector de nodos
	 * 
	 * @param node nodo a buscar
	 * @return posicion en el vector de nodos, -1 si no existe
	 */
	protected int getNode(T node) {
		for (int i = 0; i < size; i++)
			if (node.equals(this.nodes[i]))
				return i;
		return -1;
	}

	/**
	 * Inserta un nuevo nodo que se le pasa como parametro. Si ya existe, no lo
	 * inserta y devuelve false (implementado mas tarde). Si recibe un nodo nulo, no
	 * lo inserta y lanza una NullPointerException. Si no cabe, no lo inserta y
	 * lanza una FullStructureException.
	 * 
	 * @param node nuevo nodo a insertar
	 * @return true si se inserta correctamente, false si ya existe
	 * @throws NullPointerException si recibe un nodo nulo, FullStructureException
	 *                              si no cabe
	 */
	public boolean addNode(T node) {
		if (node == null)
			throw new NullPointerException();
		if (size >= nodes.length)
			throw new FullStructureException(node);
		if (getNode(node) != -1 && size >= nodes.length)
			return false;

		if (getNode(node) == -1 && size < nodes.length) {
			nodes[size] = node;
			for (int i = 0; i <= size; i++) {
				edges[size][i] = false;
				edges[i][size] = false;
				weights[size][i] = 0;
				weights[i][size] = 0;
			}
			++size;
			return true;
		}
		return false;
	}

	/**
	 * Si existe, borra el nodo deseado del vector de nodos asi como las aristas en
	 * las que forma parte y duvuelve true. Si el nodo no existe devuelve false.
	 * 
	 * @param node nodo a eliminar
	 * @return true si el nodo se elimina correctamente, false si no existe
	 * @throws NullPointerException si recibe un nodo nulo
	 */
	public boolean removeNode(T node) {
		if (node == null)
			throw new NullPointerException();

		int i = getNode(node);

		if (i >= 0) {
			--size;
			nodes[i] = nodes[size];

			for (int j = 0; j <= size; j++) {
				edges[j][i] = edges[j][size];
				edges[i][j] = edges[size][j];
				weights[i][j] = weights[size][j];
				weights[j][i] = weights[j][size];
			}

			edges[i][i] = edges[size][size];
			weights[i][i] = weights[size][size];
			return true;
		}
		return false;
	}

	/**
	 * @param node nodo a comprobar
	 * @return true si existe el nodo, false si no
	 */
	public boolean existsNode(T node) {
		if (node == null)
			return false;
		for (int i = 0; i < size; i++)
			if (node.equals(this.nodes[i]))
				return true;
		return false;
	}

	/**
	 * Comprueba si existe una arista entre dos nodos que se pasan como par�metro
	 * 
	 * @param source nodo inicial
	 * @param target nodo objetivo
	 * @return true si existe la arista entre los dos nodos, false si no existe
	 */
	public boolean existsEdge(T source, T target) {
		int i = getNode(source);
		int j = getNode(target);

		if (source == null || target == null)
			return false;
		if (i < 0 || j < 0)
			return false;
		if (edges[i][j] == false)
			return false;
		else
			return true;
	}

	/**
	 * Inserta una arista con el peso indicado (> 0) entre dos nodos, uno origen y
	 * otro destino.
	 * 
	 * @param source     nodo inicial
	 * @param target     nodo objetivo
	 * @param edgeWeight peso de la arista
	 * @return true si la inserta, false si ya existe el arco
	 * @throws ElementNotPresentException si no existe el nodo origen o destino,
	 *                                    IllegalArgumentException si el peso es
	 *                                    invalido.
	 */
	public boolean addEdge(T source, T target, double edgeWeight) {
		if (edgeWeight <= 0)
			throw new IllegalArgumentException();
		if (existsEdge(source, target))
			return false;
		if (!existsNode(source))
			throw new ElementNotPresentException(source);
		if (!existsNode(target))
			throw new ElementNotPresentException(target);

		int i = getNode(source);
		int j = getNode(target);

		edges[i][j] = true;
		weights[i][j] = edgeWeight;
		return true;
	}

	/**
	 * Borra la arista del grafo que conecta dos nodos. Si la arista existe, se
	 * borra y devuelve true. Si los nodos source o target no existen, lanza una
	 * excepcion de tipo ElementNotPresentException Si tanto source como target
	 * existen, pero la arista a eliminar no, devuelve false.
	 * 
	 * @param source nodo inicial
	 * @param target nodo objetivo
	 * @return true si la arista existe, false si no
	 * @throws ElementNotPresentException si no existen source o target
	 */
	public boolean removeEdge(T source, T target) {
		if (!existsNode(source))
			throw new ElementNotPresentException(source);
		if (!existsNode(target))
			throw new ElementNotPresentException(target);
		if (!existsEdge(source, target))
			return false;
		if (!existsNode(source))
			throw new ElementNotPresentException(source);
		if (!existsNode(target))
			throw new ElementNotPresentException(target);

		int i = getNode(source);
		int j = getNode(target);

		edges[i][j] = false;
		weights[i][j] = 0.0;

		return true;
	}

	/**
	 * Devuelve el peso de la arista que conecta dos nodos. Si los nodos source o
	 * target no existen, lanza una excepcion de tipo ElementNotPresentException Si
	 * tanto source como target existen, pero la arista a eliminar no, devuelve -1
	 * 
	 * @param source nodo inicial
	 * @param target nodo objetivo
	 * @return el peso si la arista existe, -1 si no
	 * @throws ElementNotPresentException si no existen source o target
	 */
	public double getEdge(T source, T target) {
		int i = getNode(source);
		int j = getNode(target);

		if (i < 0)
			throw new ElementNotPresentException(source);
		if (j < 0)
			throw new ElementNotPresentException(target);
		if (!existsEdge(source, target))
			return -1;

		return weights[i][j];
	}

	/**
	 * Aplica el algoritmo de Floyd al grafo actual.
	 * 
	 * @return true si logra aplicarlo correctamente, false si no (no hay nodos en
	 *         el grafo)
	 */
	public boolean floyd() {
		if (size <= 0)
			return false;

		P = inicializaCaminosFloyd();
		A = inicializaCostesFloyd();

		for (int pivot = 0; pivot < size; pivot++)
			for (int source = 0; source < size; source++)
				for (int target = 0; target < size; target++)
					if (A[source][pivot] + A[pivot][target] < A[source][target]) {
						A[source][target] = A[source][pivot] + A[pivot][target];
						P[source][target] = pivot;
					}

		return true;
	}

	/**
	 * Retorna la matriz inicial de caminos P de floyd
	 * 
	 * @return una matriz de int de tama�o size x size, con todos sus valores a -1
	 */
	public int[][] inicializaCaminosFloyd() {
		int[][] result = new int[size][size];
		for (int i = 0; i < size; i++)
			for (int j = 0; j < size; j++)
				result[i][j] = -1;
		return result;
	}

	/**
	 * Retorna la matriz inicial de costes A de floyd
	 * 
	 * @return una matriz de double de tama�o size x size, siendo sus valores 0 si i
	 *         == j, edges[i][j] si existe arista entre dos nodos, e infinito si no
	 *         existe
	 */
	public double[][] inicializaCostesFloyd() {
		double[][] result = new double[size][size];
		for (int i = 0; i < size; i++)
			for (int j = 0; j < size; j++)
				// coste de uno a si mismo = 0
				if (i == j)
					result[i][j] = 0;
				// si existe arista = weight
				else if (edges[i][j])
					result[i][j] = weights[i][j];
				// si no existe arista = infinito
				else
					result[i][j] = Double.POSITIVE_INFINITY;
		return result;
	}

	/**
	 * Lanza el recorrido en profundidad de un grafo desde un nodo determinado, No
	 * necesariamente recorre todos los nodos. Al recorrer cada nodo hace un
	 * tratamiento del mismo que consiste en un concatenar el toString del nodo y un
	 * tabulador detras
	 * 
	 * @param nodo nodo de partida
	 * @return recorrido en profundidad en una string separada por tabulaciones
	 */
	public String recorridoProfundidad(T nodo) {
		if (getFloydA() == null)
			floyd();
		if (!existsNode(nodo))
			return "\t";

		boolean[] visited = new boolean[nodes.length];
		dfResult = nodo.toString() + "\t";
		visited[getNode(nodo)] = true;

		recursiveDF(getNode(nodo), visited);

		return getDFResult();
	}

	/**
	 * M�todo auxiliar del recorrido en profundidad. Almacena en la cadena dfResult
	 * el resultado del recorrido en profundidad
	 * 
	 * @param index   nodo de partida del paso recursivo
	 * @param visited array con las posiciones ya visitadas
	 */
	private void recursiveDF(int index, boolean[] visited) {
		for (int i = 0; i < nodes.length; i++) {
			if (nodes[i] != null && weights[index][i] > 0 && visited[i] == false) {
				visited[i] = true;
				dfResult += nodes[i].toString() + "\t";
				recursiveDF(i, visited);
			}
		}
	}

	/**
	 * Indica el camino entre los nodos que se le pasan como parametros de esta
	 * forma, donde cada nodo (Origen, Destino, IntermedioN,...) se refiere al
	 * toString del nodo correspondiente.
	 * 
	 * @return -
	 *         Origen<tab>(coste0)<tab>Intermedio1<tab>(coste1)<tab>IntermedioN<tab>(costeN)<tab>Destino<tab>
	 *         - Si no hay camino: Origen<tab>(Infinity)<tab>Destino<tab> - Si
	 *         Origen y Destino coinciden: Origen<tab> - Si no existen los 2 nodos
	 *         devuelve una cadena vacia
	 */
	public String path(T origen, T destino) {
		int oIndex = getNode(origen);
		int dIndex = getNode(destino);

		// Si no existe uno de los dos nodos
		if (oIndex == -1 || dIndex == -1)
			return "";

		// Si origen coincide con destino
		if (oIndex == dIndex)
			return origen.toString() + "\t";

		// Si no hay camino
		int k = P[oIndex][dIndex];
		if (k == -1)
			return origen.toString() + "\t(Infinity)\t" + destino.toString();

		// Si es camino v�lido
		return "" + origen.toString() + recursivePath(oIndex, dIndex) + destino.toString();
	}

	/**
	 * M�todo recursivo intermediario de path que permite imprimir el camino de
	 * coste m�nimo entre dos nodos
	 * 
	 * @param origen  nodo origen
	 * @param destino nodo destino
	 * @return en el caso base, retorna el peso de ir de un nodo a otro. en el caso
	 *         general, profundiza y devuelve el toString del nodo intermedio
	 */
	private String recursivePath(int origen, int destino) {
		int k = P[origen][destino];
		if (k != -1) // caso general
			return "" + recursivePath(origen, k) + nodes[k].toString() + recursivePath(k, destino);
		return "\t(" + getFloydA()[origen][destino] + ")\t"; // caso base
	}

	/**
	 * Algoritmo de Dijkstra para encontrar el camino de coste minimo desde
	 * nodoOrigen hasta el resto de nodos. Se le pasa el nodo origen como parametro.
	 * 
	 * @param nodoOrigen nodo origen
	 * @return DijkstraDataClass con los vectores D y P correspondientes si se
	 *         aplica o null si no se puede aplicar
	 */
	public DijkstraDataClass dijkstra(T nodoOrigen) {
		int originIndex = getNode(nodoOrigen);
		if (originIndex < 0)
			return null;

		// Matriz D: Costes
		double[] D = inicializaCostesDijkstra(nodoOrigen);

		// Matriz P: Caminos
		int[] P = inicializaCaminosDijkstra(nodoOrigen);

		// Matriz S: Nodos visitados
		boolean[] S = new boolean[size];

		S[originIndex] = true;

		int w = getPivote(D, S);

		while (w != -1) {
			S[w] = true;
			for (int i = 0; i < size; i++)
				// Para todo nodo i de V-S
				// Si no ha sido visitado, existe arista, y el camino
				// nuevo calculado es menor que el de la posici�n i
				if (!S[i] && edges[w][i] && D[w] + weights[w][i] < D[i]) {
					D[i] = D[w] + weights[w][i];
					P[i] = w;
				}

			w = getPivote(D, S);
		}

		return new DijkstraDataClass(size, originIndex, D, P);
	}

	/**
	 * Retorna una matriz P inicial de caminos de Dijkstra
	 * 
	 * @param nodoOrigen nodo origen
	 * @return matriz P inicial de caminos
	 */
	private int[] inicializaCaminosDijkstra(T nodoOrigen) {
		int[] caminos = new int[size];
		for (int i = 0; i < size; i++)
			caminos[i] = -1;
		return caminos;
	}

	/**
	 * Retorna una matriz D inicial de costes de Dijkstra
	 * 
	 * @param source nodo origen
	 * @return matriz D inicial de costes
	 */
	public double[] inicializaCostesDijkstra(T source) {
		double[] costes = new double[size];
		int nodePosition = getNode(source);
		for (int i = 0; i < size; i++)
			if (nodePosition == i)
				// Coste de ir de un nodo a s� mismo
				costes[i] = 0;
			else if (edges[nodePosition][i])
				// Si existe arista, le asigno el peso de la matriz de pesos
				costes[i] = weights[nodePosition][i];
			else
				// Si no existe la arista, el peso es infinito
				costes[i] = Double.POSITIVE_INFINITY;

		return costes;
	}

	/**
	 * Retorna el elemento de menor tama�o que no est� en un array determinado
	 * 
	 * @param D matriz de elementos a examinar
	 * @param S matriz de elementos ya visitados
	 * @return posicion del elemento de menor tama�o
	 */
	public int getPivote(double[] D, boolean[] S) {
		double minor = Double.POSITIVE_INFINITY;
		int position = -1;
		for (int i = 0; i < D.length; i++)
			if (D[i] < minor && !S[i]) {
				minor = D[i];
				position = i;
			}
		return position;
	}

	/**
	 * Devuelve el coste del camino de coste minimo entre origen y destino segun
	 * Floyd. Si no se ha aplicado Floyd, lo aplica. (OJO que este metodo SI lo
	 * invoca)
	 * @param origen nodo origen
	 * @param destino nodo destino
	 * @return Camino de coste minimo entre origen y destino segun Floyd
	 * @throws ElementNotPresentException si los nodos source o target no existen
	 **/
	public double minCostPath(T origen, T destino) {
		if (A == null)
			floyd();

		int OPos = getNode(origen);
		int DPos = getNode(destino);

		if (OPos == -1)
			throw new ElementNotPresentException(origen);
		if (DPos == -1)
			throw new ElementNotPresentException(destino);

		return getFloydA()[OPos][DPos];
	}

	/**
	 * ******* EJERCICIO DE EXAMEN PROPUESTO ******* 
	 * Devuelve los nodos fuente, sumideros y anclados del grafo 
	 * en forma de String.
	 * @return nodos fuente, sumideros y anclados del grafo
	 */
	public String getGraphData() {
		String fuentes = "\t";
		String sumideros = "\t";
		String aislado = "\t";

		for (int i = 0; i < nodes.length; i++) {
			boolean esFuente = true;
			boolean esSumidero = true;
			boolean esAislado = true;

			for (int j = 0; j < nodes.length; j++) {
				if (i != j) {
					if (edges[i][j] || edges[j][i])
						esAislado = false;
					if (edges[j][i])
						esFuente = false;
					if (edges[i][j])
						esSumidero = false;
				}
			}

			if (esFuente && !esAislado)
				fuentes += nodes[i].toString() + "\t";
			if (esSumidero && !esAislado)
				sumideros += nodes[i].toString() + "\t";
			if (esAislado)
				aislado += nodes[i].toString() + "\t";
		}

		return "FUENTES: [" + fuentes + "]; SUMIDEROS: [" + sumideros + "]; AISLADOS: [" + aislado + "]";
	}
}
