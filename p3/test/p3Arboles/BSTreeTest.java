package p3Arboles;

import static org.junit.Assert.*;

import org.junit.Test;

public class BSTreeTest {

	@Test
	public void addBSTNodeTest() {
		BSTree<Integer> tree = new BSTree<Integer>();
		
		assertTrue(tree.addNode(5));
		assertTrue(tree.addNode(15));
		assertTrue(tree.addNode(21));
		assertTrue(tree.addNode(20));
		assertTrue(tree.addNode(3));
		assertTrue(tree.addNode(17));
		assertTrue(tree.addNode(18));
		assertTrue(tree.addNode(22));
		assertFalse(tree.addNode(3));
		
		System.out.println(tree.toString());
	}
	
	@Test
	public void searchBSTNodeTest() {
		BSTree<Integer> tree = new BSTree<Integer>();
		
		assertTrue(tree.addNode(5));
		assertTrue(tree.addNode(15));
		assertTrue(tree.addNode(21));
		assertTrue(tree.addNode(20));
		assertTrue(tree.addNode(3));
		assertTrue(tree.addNode(17));
		assertTrue(tree.addNode(18));
		assertTrue(tree.addNode(22));

		System.out.println("Search result: " + tree.searchNode(3));
		System.out.println("Search result: " + tree.searchNode(18));
		System.out.println("Search result: " + tree.searchNode(5));
		System.out.println("Search result: " + tree.searchNode(2));
	}
	
	@Test
	public void removeBSTNodeTest() {
		BSTree<Integer> tree = new BSTree<Integer>();
		
		assertTrue(tree.addNode(5));
		assertTrue(tree.addNode(15));
		assertTrue(tree.addNode(21));
		assertTrue(tree.addNode(20));
		assertTrue(tree.addNode(3));
		assertTrue(tree.addNode(17));
		assertTrue(tree.addNode(18));
		assertTrue(tree.addNode(22));

		System.out.println("######## INITIAL ########");
		System.out.println(tree.toString());
		assertTrue(tree.removeNode(21));
		System.out.println("----- REMOVED 21 -----");
		System.out.println(tree.toString());
		assertTrue(tree.removeNode(22));
		System.out.println("----- REMOVED 22 -----");
		System.out.println(tree.toString());
		assertTrue(tree.removeNode(17));
		System.out.println("----- REMOVED 17 -----");
		System.out.println(tree.toString());
	}
	
	@Test
	public void addAVLNodeTest() {
		AVLTree<Integer> tree = new AVLTree<Integer>();
		
		System.out.println("########## ADD AVL ###########");
		assertTrue(tree.addNode(25));
		System.out.println(tree.toString());
		assertTrue(tree.addNode(50));
		System.out.println(tree.toString());
		assertTrue(tree.addNode(75));
		System.out.println(tree.toString());
		assertTrue(tree.addNode(30));
		System.out.println(tree.toString());
		assertFalse(tree.addNode(30));
		System.out.println(tree.toString());
		assertTrue(tree.addNode(26));
		System.out.println(tree.toString());
		assertTrue(tree.addNode(27));
		System.out.println(tree.toString());
		assertTrue(tree.addNode(28));
		System.out.println(tree.toString());
		assertTrue(tree.addNode(29));
		System.out.println(tree.toString());
	}
	
	@Test
	public void searchAVLNodeTest() {
		BSTree<Integer> tree = new AVLTree<Integer>();
		
		assertTrue(tree.addNode(25));
		assertTrue(tree.addNode(50));
		assertTrue(tree.addNode(75));
		assertTrue(tree.addNode(30));
		assertTrue(tree.addNode(26));

		System.out.println("Search result: " + tree.searchNode(25));
		System.out.println("Search result: " + tree.searchNode(27));
		System.out.println("Search result: " + tree.searchNode(50));
		System.out.println("Search result: " + tree.searchNode(75));
		System.out.println("Search result: " + tree.searchNode(2));
		System.out.println("Search result: " + tree.searchNode(30));
	}

}
