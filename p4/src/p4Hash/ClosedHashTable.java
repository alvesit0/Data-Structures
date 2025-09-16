package p4Hash;

/**
 * @author Adrian Alves Morales - UO284288
 * @version 2024-25 distribuible
 *
 */
public class ClosedHashTable<T> extends AbstractHash<T> {
// IMPORTANTE
//No cambiar el nombre ni visibilidad de los atributos protected

	protected HashNode<T> associativeArray[];

	// NOTA: java tarda O(n) con los .length
	// por ello, es mejor usar hashSize
	protected int hashSize; // tamaño de la tabla, debe ser un numero primo (B de teoria)
	protected int numElems; // numero de elementos en la tabla en cada momento.

	public static final int LINEAL = 0; // Tipo de exploracion en caso de colision, por defecto sera LINEAL
	public static final int CUADRATICA = 1;
	public static final int DOBLEHASH = 2;
	
	protected double fcUP;
	protected double fcDOWN;
	
	private static final double MIN_FC = 0.16;
	private static final double MAX_FC = 0.5;

	protected int exploracion; // exploracion que se realizara en caso de colision (LINEAL por defecto)

	/**
	 * Constructor para fijar el tamanio al numero primo >= que el parametro y el
	 * tipo de exploracion al indicado el tipo de exploracion(LINEAL=0,
	 * CUADRATICA=1, ...), si invalido LINEAL
	 */
	@SuppressWarnings("unchecked")
	public ClosedHashTable(int tam, int expl) {
		hashSize = nextPrimeNumber(tam);// Establece un tamanio valido si tam no es primo
		associativeArray = (HashNode<T>[]) new HashNode[hashSize]; // Crea el array de HashNode's
		
		for (int i = 0; i < tam; i++) // Rellenamos el array de HashNode
			associativeArray[i] = new HashNode<T>();

		switch (expl) {
		case CUADRATICA:
			this.exploracion = CUADRATICA;
			break;
		case DOBLEHASH:
			this.exploracion = DOBLEHASH;
			break;
		default:
			this.exploracion = LINEAL;
		}
		
		this.fcUP = MAX_FC;
		this.fcDOWN = MIN_FC;
	}

	/**
	 * Constructor para fijar el tamanio al numero primo >= que el parametro. Se le
	 * pasa el tamanio de la table Hash, si no es un numero primo lo ajusta al primo
	 * superior el factor de carga limite, por encima del cual hay que redispersar
	 * (directa) el factor de carga limite, por debajo del cual hay que redispersar
	 * (inversa) el tipo de exploracion(LINEAL=0, CUADRATICA=1, ...), si invalido
	 * LINEAL
	 */
	public ClosedHashTable(int tam, double fcUP, double fcDOWN, int expl) { // Para la segunda clase
		this(tam, expl);
		
		this.fcUP = fcUP;
		this.fcDOWN = fcDOWN;
	}

	/**
	 * Retorna el numero de elementos actualmente almacenados en la tabla
	 */
	@Override
	public int getNumOfElems() {
		return numElems;
	}

	/**
	 * Retorna el tamanio maximo de la tabla
	 */
	@Override
	public int getSize() {
		return hashSize;
	}
	
	/**
	 * Retorna el FC actual de la tabla, calculado dinamicamente
	 * @return FC actual de la tabla
	 */
	public double getFC() {
		return (getNumOfElems() * 1.0) / getSize();
	}

	/**
	 * @see AbstractHash#remove Redefinicion para tablas hash cerradas, 
	 * con redispersion
	 */
	@Override
	public boolean add(T elem) {
		if (elem == null)
			throw new NullPointerException("Element to insert is null.");
		if (numElems == hashSize)
			return false; // si esta llena

		int position = fHash(elem);
		int iteration = 0;

		while (iteration < hashSize) {
			HashNode<T> actual = associativeArray[position];

			// la posicion no esta llena: la rellenamos
			if (actual.getStatus() != HashNode.LLENO) {
				actual.setInfo(elem);
				numElems++;
				if (getFC() > this.fcUP) 
					reDispersion();
				return true;
			}

			iteration++;
			position = fExploracion(elem, iteration);
		}

		return false;
	}

	/**
	 * @see AbstractHash#remove Redefinicion para tablas hash cerradas, 
	 * con redispersion
	 */
	@Override
	public T find(T elem) {
		int position = fHash(elem);
		int iteration = 0;

		while (iteration < hashSize) {
			HashNode<T> current = associativeArray[position];

			// si esta vacio no esta en la tabla
			if (current.getStatus() == HashNode.VACIO)
				return null;

			// si esta lleno y es el mismo, hemos encontrado el nodo
			if (current.getStatus() == HashNode.LLENO && elem.equals(current.getInfo()))
				return current.getInfo();

			iteration++;
			position = fExploracion(elem, iteration);
		}

		return null;
	}

	/**
	 * @see AbstractHash#remove Redefinicion para tablas hash cerradas, 
	 * con redispersion
	 */
	@Override
	public boolean remove(T elem) {
		if (elem == null)
			throw new NullPointerException("Element to remove is null.");
		if (find(elem) == null)
			return false;

		int position = fHash(elem);
		int iteration = 0;

		while (iteration < hashSize) {
			HashNode<T> actual = associativeArray[position];

			if (actual.getStatus() == HashNode.VACIO)
				return false;

			// si esta lleno y es el mismo, hemos encontrado el nodo: lo borramos
			if (actual.getStatus() == HashNode.LLENO && elem.equals(actual.getInfo())) {
				numElems--;
				actual.remove();
				if (getFC() < this.fcDOWN) 
					inverseReDispersion();
				return true;
			}

			iteration++;
			position = fExploracion(elem, iteration);
		}

		return false;
	}

	/**
	 * Devuelve la posicion que le corresponde a la iteracion indicada en el
	 * parametro "iteracion", de la funcion de exploracion definida en la tabla
	 * (atributo exploracion), que le corresponde al elemento del parametro "elem".
	 * Notese que si la iteracion es 0, el resultado seria fHash(elem)
	 */
	protected int fExploracion(T elem, int iteracion) {
		int position = fHash(elem);
		switch (this.exploracion) {
		case LINEAL:
			return (position + iteracion) % getSize();
		case CUADRATICA:
			return (position + iteracion * iteracion) % getSize();
		case DOBLEHASH:
			// h(elem) = R - (fHash(elem) % R)
			return (position + iteracion * h(elem)) % getSize();
		}
		return 0;
	}
	
	/**
	 * Funcion para calcular h de la exploracion doble hash
	 * @param x elemento
	 * @return R - (fHash(x) % R)
	 */
	private int h(T x) {
		int R = previousPrimeNumber(getSize() - 1);
		int positiveValue = fHash(x) % R;
		return R - positiveValue;
	}
	
	/**
	 * Realiza una redispersion sobre la tabla
	 */
	@SuppressWarnings("unchecked")
	protected boolean reDispersion() {
		// Nuevo tamanio
		int newSize = nextPrimeNumber(getSize() * 2);
		
		// Almacenamos la tabla actual y su tamanio
		HashNode<T>[] previousAsocArray = associativeArray;
		int previousSize = getSize();
		
		// Reiniciamos la tabla
		this.numElems = 0;
		this.hashSize = newSize;
		this.associativeArray = (HashNode<T>[]) new HashNode[newSize];
		for (int i = 0; i < newSize; i++)
			this.associativeArray[i] = new HashNode<T>();
		
		// Aniadimos los nodos que ya estaban
		for (int i = 0; i < previousSize; i++)
			if (previousAsocArray[i].getStatus() == HashNode.LLENO)
				add(previousAsocArray[i].getInfo());
		
		return true;
	}

	/**
	 * Realiza una redispersion inversa sobre la tabla
	 */
	@SuppressWarnings("unchecked")
	protected boolean inverseReDispersion() { // Para la segunda clase
		// Nuevo tamanio
		int newSize = previousPrimeNumber(getSize() / 2);

		// Almacenamos la tabla actual y su tamanio
		HashNode<T>[] previousAsocArray = associativeArray;
		int previousSize = getSize();

		// Reiniciamos la tabla
		this.numElems = 0;
		this.hashSize = newSize;
		this.associativeArray = (HashNode<T>[]) new HashNode[newSize];
		for (int i = 0; i < newSize; i++)
			this.associativeArray[i] = new HashNode<T>();

		// Aniadimos los nodos que ya estaban
		for (int i = 0; i < previousSize; i++)
			if (previousAsocArray[i].getStatus() == HashNode.LLENO)
				add(previousAsocArray[i].getInfo());

		return true;
	}

	/**
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		StringBuilder cadena = new StringBuilder();
		for (int i = 0; i < getSize(); i++) {
			cadena.append(associativeArray[i]);
			cadena.append(";");
		}
		cadena.append("[Size: ");
		cadena.append(getSize());
		cadena.append(" Num.Elems.: ");
		cadena.append(getNumOfElems());
		cadena.append("]");
		return cadena.toString();
	}
}
