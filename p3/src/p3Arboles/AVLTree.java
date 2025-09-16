package p3Arboles;

/**
 * Clase derivada de BSTree añadiendo funcionalidad de AVL.
 * 
 * @author Adrián Alves Morales - UO284288
 * @version 2024-25 distribuible
 */
public class AVLTree<T extends Comparable<T>> extends BSTree<T> {

	/**
	 * Constructor
	 */
	public AVLTree() { }
	
	protected AVLNode<T> getRoot() {
		return (AVLNode<T>) super.getRoot();
	}
	
	/*
	 * (non-Javadoc)
	 * 
	 * @see BSTree#addNode(java.lang.Comparable) Redefine inserción para
	 * funcionalidad AVL
	 */
	public boolean addNode(T info) {
		if (info == null) throw new NullPointerException("Element to insert is null.");
		if (searchNode(info) != null) return false;
		
		setRoot(addNodeR(getRoot(), info));
		return true;
	}
	
	private AVLNode<T> addNodeR(AVLNode<T> node, T info) {
		if (node == null) return new AVLNode<T>(info);
		
		int comparison = info.compareTo(node.getInfo());
		
		if (comparison < 0) {
			node.setLeft(addNodeR(node.getLeft(), info));
			node = updateAndBalanceIfNecesary(node);
		}
		
		if (comparison > 0) {
			node.setRight(addNodeR(node.getRight(), info));
			node = updateAndBalanceIfNecesary(node);
		}
		
		return node;
	}

	/**
	 * Actualiza la altura y el factor de equilibrio de un nodo, y realiza
     * rotaciones si es necesario para mantener el balance del árbol.
     * 
     * @param node el nodo a actualizar y balancear.
     * @return el nodo raíz actualizado del subárbol balanceado.
	 */
	private AVLNode<T> updateAndBalanceIfNecesary(AVLNode<T> node) {
		node.updateHeight();
		if (node.getBF() == -2)
			if (node.getLeft().getBF() == 1)
				node = doubleLeftRotation(node);
			else // -1 o cero
				node = singleLeftRotation(node);
		else if (node.getBF() == 2)
			if (node.getRight().getBF() == -1)
				node = doubleRightRotation(node);
			else // 1 o cero
				node = singleRightRotation(node);
		return node;
	}

	/**
	 * Realiza una rotación simple hacia la izquierda en un subárbol.
     * 
     * @param node la raíz del subárbol a rotar.
     * @return la nueva raíz del subárbol después de la rotación.
	 */
	private AVLNode<T> singleLeftRotation(AVLNode<T> node) {
		AVLNode<T> aux = node.getLeft();
		node.setLeft(aux.getRight());
		node.updateHeight();
		aux.setRight(node);
		aux.updateHeight();
		return aux;
	}

	/**
	 * Realiza una rotación doble hacia la izquierda en un subárbol.
     * 
     * @param node la raíz del subárbol a rotar.
     * @return la nueva raíz del subárbol después de la rotación.
	 */
	private AVLNode<T> doubleLeftRotation(AVLNode<T> node) {
		node.setLeft(singleRightRotation(node.getLeft()));
		return singleLeftRotation(node);
	}

	/**
	 * Realiza una rotación simple hacia la derecha en un subárbol.
     * 
     * @param node la raíz del subárbol a rotar.
     * @return la nueva raíz del subárbol después de la rotación.
	 */
	private AVLNode<T> singleRightRotation(AVLNode<T> node) {
		AVLNode<T> aux = node.getRight();
		node.setRight(aux.getLeft());
		node.updateHeight();
		aux.setLeft(node);
		aux.updateHeight();
		return aux;
	}

	/**
	 * Realiza una rotación doble hacia la derecha en un subárbol.
     * 
     * @param node la raíz del subárbol a rotar.
     * @return la nueva raíz del subárbol después de la rotación.
	 */
	private AVLNode<T> doubleRightRotation(AVLNode<T> node) {
		node.setRight(singleLeftRotation(node.getRight()));
		return singleRightRotation(node);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see BSTree#removeNode(java.lang.Comparable) Redefinición para incluir
	 * características AVL
	 */
	public boolean removeNode(T info) {
		if (info == null) throw new NullPointerException("Element to remove is null.");
		if (searchNode(info) == null) return false;
		
		setRoot(recursiveRemoveNode(getRoot(), info));
		return true;
	}
	
	private AVLNode<T> recursiveRemoveNode(AVLNode<T> node, T info) {
		if (node == null) return null;

		int comparison = info.compareTo(node.getInfo());

		if (comparison < 0) {
			node.setLeft(recursiveRemoveNode(node.getLeft(), info));
			return updateAndBalanceIfNecesary(node);
		}

		if (comparison > 0) {
			node.setRight(recursiveRemoveNode(node.getRight(), info));
			return updateAndBalanceIfNecesary(node);
		}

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
		AVLNode<T> aux = recursiveSearchSmallest(node.getRight());
		node.setRight(recursiveRemoveNode(node.getRight(), aux.getInfo()));
		node.setInfo(aux.getInfo());
		return updateAndBalanceIfNecesary(node);
	}

	/**
	 * Busca el hijo más grande de un nodo
	 * @param node nodo padre a examinar
	 * @return hijo más grande
	 */
	private AVLNode<T> recursiveSearchSmallest(AVLNode<T> node) {
		if (node.getLeft() == null) return node;
		return recursiveSearchSmallest(node.getLeft());
	}
}
