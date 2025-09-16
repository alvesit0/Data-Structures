package p3Arboles;

import org.junit.Test;

public class AVLTestSesion10PedidaPorNestor {

	/**
	 * Rotación simple izquierda [-2, -1]. Nodo eliminado tiene dos hijos.
	 */
	@Test
	public void simpleLeftRemove1() {
		AVLTree<Integer> tree = new AVLTree<Integer>();

		System.out.println("########## [-2, -1] ###########");
		System.out.println("---> ANTES:");
		tree.addNode(100);
		tree.addNode(120);
		tree.addNode(90);
		tree.addNode(140);
		tree.addNode(80);
		tree.addNode(110);
		tree.addNode(150);
		System.out.println(tree.toString());

		System.out.println("---> DESPUES DE BORRAR 120:");
		tree.removeNode(120);

		System.out.println(tree.toString());
	}

	/**
	 * Rotación simple izquierda [-2, 0]. Nodo eliminado tiene un hijo derecho.
	 */
	@Test
	public void simpleLeftRemove2() {
		AVLTree<Integer> tree = new AVLTree<Integer>();

		System.out.println("########## [-2, 0] ###########");
		System.out.println("---> ANTES:");
		tree.addNode(100);
		tree.addNode(120);
		tree.addNode(60);
		tree.addNode(130);
		tree.addNode(50);
		tree.addNode(70);
		tree.addNode(40);
		tree.addNode(55);
		tree.addNode(65);
		tree.addNode(75);
		System.out.println(tree.toString());

		System.out.println("---> DESPUES DE BORRAR 120:");
		tree.removeNode(120);

		System.out.println(tree.toString());
	}

	/**
	 * Rotaci�n doble izquierda [-2, 1]. Nodo eliminado tiene un hijo derecho.
	 */
	@Test
	public void doubleLeftRemove() {
		AVLTree<Integer> tree = new AVLTree<Integer>();

		System.out.println("########## [-2, 1] ###########");
		System.out.println("---> ANTES:");
		tree.addNode(20);
		tree.addNode(10);
		tree.addNode(30);
		tree.addNode(5);
		tree.addNode(15);
		tree.addNode(12);
		tree.addNode(14);
		System.out.println(tree.toString());

		System.out.println("---> DESPUES DE BORRAR 20:");
		tree.removeNode(20);

		System.out.println(tree.toString());
	}

	/**
	 * Rotaci�n doble derecha [2, -1]. Nodo eliminado tiene un hijo derecho.
	 */
	@Test
	public void doubleRightRemove() {
		AVLTree<Integer> tree = new AVLTree<Integer>();

		System.out.println("########## [2, -1] ###########");
		System.out.println("---> ANTES:");
		tree.addNode(10);
		tree.addNode(5);
		tree.addNode(20);
		tree.addNode(15);
		tree.addNode(25);
		tree.addNode(17);
		tree.addNode(18);
		System.out.println(tree.toString());

		System.out.println("---> DESPUES DE BORRAR 20:");
		tree.removeNode(20);

		System.out.println(tree.toString());
	}

	/**
	 * Rotaci�n simple derecha [2, 0]. Nodo eliminado no tiene hijos.
	 */
	@Test
	public void simpleRightRemove1() {
		AVLTree<Integer> tree = new AVLTree<Integer>();

		System.out.println("########## [2, 0] ###########");
		System.out.println("---> ANTES:");
		tree.addNode(10);
		tree.addNode(5);
		tree.addNode(20);
		tree.addNode(15);
		tree.addNode(25);
		System.out.println(tree.toString());

		System.out.println("---> DESPUES DE BORRAR 25:");
		tree.removeNode(25);

		System.out.println(tree.toString());
	}

	/**
	 * Rotaci�n simple derecha [2, 1]. Nodo eliminado tiene un hijo izquierdo.
	 */
	@Test
	public void simpleRightRemove2() {
		AVLTree<Integer> tree = new AVLTree<Integer>();

		System.out.println("########## [2, 1] ###########");
		System.out.println("---> ANTES:");
		tree.addNode(100);
		tree.addNode(120);
		tree.addNode(90);
		tree.addNode(140);
		tree.addNode(80);
		tree.addNode(110);
		tree.addNode(150);
		System.out.println(tree.toString());

		System.out.println("---> DESPUES DE BORRAR 90:");
		tree.removeNode(90);

		System.out.println(tree.toString());
	}
	
	@Test
	public void extraTest() {
		AVLTree<Integer> tree = new AVLTree<Integer>();

		System.out.println("########## EXTRA ###########");
		System.out.println("---> ANTES:");
		tree.addNode(30);
		tree.addNode(8);
		tree.addNode(35);
		tree.addNode(5);
		tree.addNode(10);
		tree.addNode(32);
		tree.addNode(50);
		tree.addNode(1);
		tree.addNode(34);
		tree.addNode(40);
		tree.addNode(56);
		tree.addNode(45);
		System.out.println(tree.toString());

		System.out.println("---> DESPUES DE BORRAR 30:");
		tree.removeNode(30);

		System.out.println(tree.toString());
		
		System.out.println("---> DESPUES DE BORRAR 10:");
		tree.removeNode(10);

		System.out.println(tree.toString());
		
		System.out.println("---> DESPUES DE BORRAR 40:");
		tree.removeNode(40);

		System.out.println(tree.toString());
		
		System.out.println("---> DESPUES DE BORRAR 5:");
		tree.removeNode(5);

		System.out.println(tree.toString());
		
		System.out.println("---> DESPUES DE BORRAR 1:");
		tree.removeNode(1);

		System.out.println(tree.toString());
	}
}
