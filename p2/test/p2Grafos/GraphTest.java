package p2Grafos;

import static org.junit.Assert.*;

import org.junit.Test;

/**
 * Tests personales desarrollados durante las clases de laboratorio
 * @author Adrián Alves Morales (UO284288)
 * @version 2024-25
 */
public class GraphTest {

	@Test
	public void addNodeTest() {
		Graph<Character> graph = new Graph<Character>(4);

		assertTrue(graph.addNode('A'));
		assertTrue(graph.addNode('B'));
		assertTrue(graph.addNode('C'));
		assertTrue(graph.addNode('D'));
		assertEquals(0, graph.getNode('A'));
		
		try {
			graph.addNode(null); 
			fail();
		} catch (NullPointerException e) {}
		
		try {
			graph.addNode('E'); 
			fail();
		} catch (FullStructureException e) {}
		
		System.out.println(graph.toString());
	}
	
	@Test
	public void getNodeTest() {
		Graph<Integer> graph = new Graph<Integer>(3);

		assertTrue(graph.addNode(1));
		assertTrue(graph.addNode(5));
		assertTrue(graph.addNode(4));
		assertEquals(1, graph.getNode(5));
		assertEquals(0, graph.getNode(1));
		assertEquals(-1, graph.getNode(2));
		
		System.out.println(graph.toString());
	}
	
	@Test
	public void addEdgeTest() {
		Graph<Character> graph = new Graph<Character>(4);

		assertTrue(graph.addNode('A'));
		assertTrue(graph.addNode('B'));
		assertTrue(graph.addNode('C'));
		assertTrue(graph.addNode('D'));
		
		graph.addEdge('A', 'B', 5);
		graph.addEdge('D', 'D', 3);
		
		try {
			graph.addEdge('A', 'C', -3); 
			fail();
		} catch (IllegalArgumentException e) {}
		
		try {
			graph.addEdge('W', 'C', 2); 
			fail();
		} catch (ElementNotPresentException e) {}
		
		try {
			graph.addEdge('A', 'W', 2); 
			fail();
		} catch (ElementNotPresentException e) {}
		
		assertFalse(graph.addEdge('A', 'B', 5));
		
		System.out.println(graph.toString());
	}
	
	@Test
	public void removeNodeTest() {
		Graph<Character> graph = new Graph<Character>(5);

		assertTrue(graph.addNode('A'));
		assertTrue(graph.addNode('B'));
		assertTrue(graph.addNode('C'));
		assertTrue(graph.addNode('D'));
		assertTrue(graph.addNode('E'));
		
		graph.addEdge('A', 'B', 5);
		graph.addEdge('A', 'C', 7);
		graph.addEdge('D', 'D', 3);
		
		assertTrue(graph.removeNode('B'));
		assertTrue(graph.removeNode('C'));
		assertTrue(graph.removeNode('D'));
		assertTrue(graph.removeNode('E'));
		assertFalse(graph.removeNode('W'));
		try {
			graph.removeNode(null); 
			fail();
		} catch (NullPointerException e) {}
		
		System.out.println(graph.toString());
	}
	
	@Test
	public void dijkstraInitialCostTest() {
		Graph<Integer> graph = new Graph<Integer>(6);
		
		graph.addNode(1);
		graph.addNode(2);
		graph.addNode(3);
		graph.addNode(4);
		graph.addNode(5);
		graph.addNode(6);
		
		graph.addEdge(1, 2, 4);
		graph.addEdge(1, 3, 2);
		graph.addEdge(2, 4, 5);
		graph.addEdge(3, 2, 1);
		graph.addEdge(3, 4, 8);
		graph.addEdge(4, 6, 6);
		graph.addEdge(3, 5, 10);
		graph.addEdge(4, 5, 2);
		graph.addEdge(5, 6, 2);
		
		double[] expected = {
				0, 
				4, 
				2, 
				Double.POSITIVE_INFINITY, 
				Double.POSITIVE_INFINITY, 
				Double.POSITIVE_INFINITY
			};
		
		assertArrayEquals(expected, graph.inicializaCostesDijkstra(1), 0.5);
	}
	
	@Test
	public void dijkstraPivotTest() {
		Graph<Integer> graph = new Graph<Integer>(6);
		
		graph.addNode(1);
		graph.addNode(2);
		graph.addNode(3);
		graph.addNode(4);
		graph.addNode(5);
		graph.addNode(6);
		
		graph.addEdge(1, 2, 4);
		graph.addEdge(1, 3, 2);
		graph.addEdge(2, 4, 5);
		graph.addEdge(3, 2, 1);
		graph.addEdge(3, 4, 8);
		graph.addEdge(4, 6, 6);
		graph.addEdge(3, 5, 10);
		graph.addEdge(4, 5, 2);
		graph.addEdge(5, 6, 2);
		
		boolean[] S = {true, false, false, false, false, false};
		double[] D = graph.inicializaCostesDijkstra(1);
		
		assertEquals(2, graph.getPivote(D, S));
	}
	
	@Test
	public void dijkstraTest() {
		Graph<Integer> graph = new Graph<Integer>(6);
		
		graph.addNode(1);
		graph.addNode(2);
		graph.addNode(3);
		graph.addNode(4);
		graph.addNode(5);
		graph.addNode(6);
		
		graph.addEdge(1, 2, 4);
		graph.addEdge(1, 3, 2);
		graph.addEdge(2, 4, 5);
		graph.addEdge(3, 2, 1);
		graph.addEdge(3, 4, 8);
		graph.addEdge(4, 6, 6);
		graph.addEdge(3, 5, 10);
		graph.addEdge(4, 5, 2);
		graph.addEdge(5, 6, 2);
		
		DijkstraDataClass result = graph.dijkstra(1);
		
		double[] expectedCostsD = {0, 3, 2, 8, 10, 12};
		// -1 en 0 porque es la posicion de partida
		// -1 en 2 porque está conectado directamente al nodo de partida
		int[] expectedPathP = {-1, 2, -1, 1, 3, 4};
		
		assertArrayEquals(expectedCostsD, result.getdDijkstra(), 0.5);
		assertArrayEquals(expectedPathP, result.getpDijkstra());
	}
	
	@Test
	public void floydInitialCostTest() {
		Graph<Integer> graph = new Graph<Integer>(5);
		
		graph.addNode(1);
		graph.addNode(2);
		graph.addNode(3);
		graph.addNode(4);
		graph.addNode(5);
		
		graph.addEdge(1, 2, 5);
		graph.addEdge(2, 4, 3);
		graph.addEdge(4, 1, 6);
		graph.addEdge(1, 3, 1);
		graph.addEdge(3, 5, 2);
		graph.addEdge(4, 5, 4);
		
		graph.floyd();
		
		double[][] expectedCosts = {
				{0, 5, 1, Double.POSITIVE_INFINITY, Double.POSITIVE_INFINITY},
				{Double.POSITIVE_INFINITY, 0, Double.POSITIVE_INFINITY, 3, Double.POSITIVE_INFINITY},
				{Double.POSITIVE_INFINITY, Double.POSITIVE_INFINITY, 0, Double.POSITIVE_INFINITY, 2},
				{6, Double.POSITIVE_INFINITY, Double.POSITIVE_INFINITY, 0, 4},
				{Double.POSITIVE_INFINITY, Double.POSITIVE_INFINITY, Double.POSITIVE_INFINITY, Double.POSITIVE_INFINITY, 0}
		};
		
		int[][] expectedPaths = {
				{-1, -1, -1, -1, -1},
				{-1, -1, -1, -1, -1},
				{-1, -1, -1, -1, -1},
				{-1, -1, -1, -1, -1},
				{-1, -1, -1, -1, -1}
		};
		
		assertArrayEquals(expectedCosts, graph.inicializaCostesFloyd());
		assertArrayEquals(expectedPaths, graph.inicializaCaminosFloyd());
	}
	
	@Test
	public void floydTest() {
		Graph<Integer> graph = new Graph<Integer>(5);
		
		graph.addNode(1);
		graph.addNode(2);
		graph.addNode(3);
		graph.addNode(4);
		graph.addNode(5);
		
		graph.addEdge(1, 2, 5);
		graph.addEdge(2, 4, 3);
		graph.addEdge(4, 1, 6);
		graph.addEdge(1, 3, 1);
		graph.addEdge(3, 5, 2);
		graph.addEdge(4, 5, 4);
		
		graph.floyd();
		
		double INF = Double.POSITIVE_INFINITY;
		
		double[][] expectedCosts = {
				{0, 5, 1, 8, 3},
				{9, 0, 10, 3, 7},
				{INF, INF, 0, INF, 2},
				{6, 11, 7, 0, 4},
				{INF, INF, INF, INF, 0}
		};
		
		int[][] expectedPaths = {
				{-1, -1, -1, 1, 2},
				{3, -1, 3, -1, 3},
				{-1, -1, -1, -1, -1},
				{-1, 0, 0, -1, -1},
				{-1, -1, -1, -1, -1}
		};
		
		assertArrayEquals(expectedCosts, graph.getFloydA());
		assertArrayEquals(expectedPaths, graph.getFloydP());
	}
	
	@Test
	public void pathTest() {
		Graph<Integer> graph = new Graph<Integer>(5);
		
		graph.addNode(1);
		graph.addNode(2);
		graph.addNode(3);
		graph.addNode(4);
		graph.addNode(5);
		
		graph.addEdge(1, 2, 5);
		graph.addEdge(2, 4, 3);
		graph.addEdge(4, 1, 6);
		graph.addEdge(1, 3, 1);
		graph.addEdge(3, 5, 2);
		graph.addEdge(4, 5, 4);
		
		graph.floyd();
		
		// Nodos no existen
		assertEquals("", graph.path(6, 7));
		assertEquals("", graph.path(4, 7));
		
		// Camino a si mismo
		assertEquals("2\t", graph.path(2, 2));
		
		// Camino no existe
		assertEquals("5\t(Infinity)\t3", graph.path(5, 3));
		
		// Caminos de coste minimo
		assertEquals("2\t(3.0)\t4\t(6.0)\t1\t(1.0)\t3", graph.path(2, 3));
	}
	
	@Test
	public void graphDataTest() {
		Graph<Integer> graph = new Graph<Integer>(6);
		
		graph.addNode(1);
		graph.addNode(2);
		graph.addNode(3);
		graph.addNode(4);
		graph.addNode(5);
		graph.addNode(6);
		
		graph.addEdge(1, 2, 5);
		graph.addEdge(2, 4, 3);
//		graph.addEdge(4, 1, 6);
		graph.addEdge(1, 3, 1);
		graph.addEdge(3, 5, 2);
		graph.addEdge(4, 5, 4);
		
		graph.floyd();
		
		System.out.println(graph.getGraphData());
	}
}
