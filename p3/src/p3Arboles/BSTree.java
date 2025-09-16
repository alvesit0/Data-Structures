package p3Arboles;

/**
 * Clase que implementa un Árbol Binario de Búsqueda (BST).
 * 
 * @author Adrian Alves Morales - UO284288
 * @version 2024-25 distribuible
 */
public class BSTree<T extends Comparable<T>> extends AbstractTree<T> {

	/**
	 * Getter del nodo raiz del arbol.
	 * @return el nodo raíz del árbol.
	 */
	protected BSTNode<T> getRoot() {
		return (BSTNode<T>) super.getRoot();
	}

	/**
	 * Inserta un nodo en el árbol.
     * 
     * @param info elemento a insertar, el cual es un comparable.
     * @return true si el nodo fue insertado correctamente,
     *         false si el nodo ya existía.
     * @throws NullPointerException si info es null.
	 */
	public boolean addNode(T info) {
		if (info == null) throw new NullPointerException("Element to insert is null.");
		if (searchNode(info) != null) return false;
		
		setRoot(recursiveAddNode(getRoot(), info));
		return true;
	}
	
	private BSTNode<T> recursiveAddNode(BSTNode<T> node, T info) {
		if (node == null) return new BSTNode<T>(info);
		
		int comparison = info.compareTo(node.getInfo());
		
		if (comparison < 0)
			node.setLeft(recursiveAddNode(node.getLeft(), info));
		
		if (comparison > 0)
			node.setRight(recursiveAddNode(node.getRight(), info));
		
		return node;
	}

	/**
	 * Busca un nodo en el árbol.
	 * @param info elemento a buscar, el cual es un comparable.
     * @return el elemento encontrado que es igual al buscado, o null si no se encuentra.
     */
	public T searchNode(T info) {
		if (info == null) return null;
		return recursiveSearchNode(getRoot(), info);
	}
	
	private T recursiveSearchNode(BSTNode<T> node, T info) {
		// Caso base
		if (node == null) 
			return null;
		
		if (node.getInfo().equals(info)) {
			return node.getInfo();
		}
		
		// Caso general
		int comparison = info.compareTo(node.getInfo());
		
		if (comparison < 0)
			return recursiveSearchNode(node.getLeft(), info);
		if (comparison > 0)
			return recursiveSearchNode(node.getRight(), info);
		return null;
	}

	/**
	 * Genera un String con el recorrido en pre-orden (izquierda-derecha) (toString
	 * de los nodos con un tabulador detras de cada nodo)
	 * @return una cadena que representa los elementos en preorden.
	 */
	public String preOrder() {
		String cadena = recursivePreOrder(getRoot());
		return cadena.substring(1, cadena.length());
	}
	
	private String recursivePreOrder(BSTNode<T> node) {
		if (node == null) return "";
		return  node.toString() + "\t"
				+ recursivePreOrder(node.getLeft()) 
				+ recursivePreOrder(node.getRight());
	}

	/**
	 * Genera un String con el recorrido en post-orden (izquierda-derecha) (toString
	 * de los nodos con un tabulador detras de cada nodo)
	 * @return una cadena que representa los elementos en postorden.
	 */
	public String postOrder() {
		String cadena = recursivePostOrder(getRoot());
		return cadena.substring(1, cadena.length());
	}
	
	private String recursivePostOrder(BSTNode<T> node) {
		if (node == null) return "";
		return  recursivePostOrder(node.getLeft()) 
				+ recursivePostOrder(node.getRight())
				+ node.toString() + "\t";
	}

	/**
	 * Genera un String con el recorrido en in-orden (izquierda-derecha) (toString
	 * de los nodos con un tabulador detras de cada nodo)
	 * @return una cadena que representa los elementos en inorden.
	 */
	public String inOrder() {
		String cadena = recursiveInOrder(getRoot());
		return cadena.substring(1, cadena.length());
	}
	
	private String recursiveInOrder(BSTNode<T> node) {
		if (node == null) return "";
		return  recursiveInOrder(node.getLeft()) 
				+ node.toString() + "\t"
				+ recursiveInOrder(node.getRight());
	}

	/**
	 * Elimina un nodo del árbol.
	 * @param info el elemento a eliminar, el cual es un comparable.
     * @return true si el nodo fue eliminado correctamente,
     *         false si el nodo no se encuentra en el árbol.
     * @throws NullPointerException si info es null.
	 */
	public boolean removeNode(T info) {
		if (info == null) throw new NullPointerException("Element to remove is null.");
		if (searchNode(info) == null) return false;
		
		setRoot(recursiveRemoveNode(getRoot(), info));
		return true;
	}
	
	private BSTNode<T> recursiveRemoveNode(BSTNode<T> node, T info) {
		if (node == null) return null;
		
		int comparison = info.compareTo(node.getInfo());
		
		// Caso general
		if (comparison < 0) {
			node.setLeft(recursiveRemoveNode(node.getLeft(), info));
			return node;
		}
		
		if (comparison > 0) {
			node.setRight(recursiveRemoveNode(node.getRight(), info));
			return node;
		}
		
		// Caso base: Estamos en el nodo a borrar
		// Caso 1: Nodo hoja
		if (node.getLeft() == null && node.getRight() == null) 
			return null;
		
		// Caso 2: Solo hijo derecho
		if (node.getLeft() == null && node.getRight() != null)
			return node.getRight();
		
		// Caso 3: Solo hijo izquierdo
		if (node.getLeft() != null && node.getRight() == null)
			return node.getLeft();
		
		// Caso 4: Dos hijos no vacíos
		BSTNode<T> aux = recursiveSearchLargest(node.getLeft());
		node.setLeft(recursiveRemoveNode(node.getLeft(), aux.getInfo()));
		node.setInfo(aux.getInfo());
		return node;
	}
	
	/**
	 * Busca el hijo más grande de un nodo
	 * @param node nodo padre a examinar
	 * @return hijo más grande
	 */
	private BSTNode<T> recursiveSearchLargest(BSTNode<T> node) {
		if (node.getRight() == null) return node;
		return recursiveSearchLargest(node.getRight());
	}
}