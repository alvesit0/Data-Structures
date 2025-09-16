package recursividad;

import static org.junit.Assert.*;

import org.junit.Test;

/**
 * Clase que contiene métodos de prueba de los algoritmos recursivos
 * @author Adrián Alves Morales (UO284288)
 */
public class Algoritm {

	/**
	 * Test de recursiveFactorial e iterativeFactorial
	 */
	@Test
	public void testFactorial() {
		assertEquals(Algoritmos.recursiveFactorial(0), 1.0, 0.5);
		assertEquals(Algoritmos.recursiveFactorial(5), 120.0, 0.5);
		assertEquals(Algoritmos.recursiveFactorial(13), 6227020800.0, 0.5);
		
		assertEquals(Algoritmos.iterativeFactorial(0), 1.0, 0.5);
		assertEquals(Algoritmos.iterativeFactorial(5), 120.0, 0.5);
		assertEquals(Algoritmos.iterativeFactorial(13), 6227020800.0, 0.5);
	}
	
	/**
	 * Test de recursivePowAny e iterativePow
	 */
	@Test
	public void testPot() {
		assertEquals(Algoritmos.recursivePowAny(0, 2), 1.0, 0.5);
		assertEquals(Algoritmos.recursivePowAny(4, 2), 16.0, 0.5);
		assertEquals(Algoritmos.recursivePowAny(24, 2), 16777216.0, 0.5);
		
		assertEquals(Algoritmos.iterativePow(0, 2), 1, 0.5);
		assertEquals(Algoritmos.iterativePow(4, 2), 16, 0.5);
		assertEquals(Algoritmos.iterativePow(24, 2), 16777216.0, 0.5);
	}
	
	/**
	 * Test de recursiveFibonacci e iterativeFibonacci
	 */
	@Test
	public void testFibonacci() {
		assertEquals(Algoritmos.recursiveFibonacci(0), 1, 0.5);
		assertEquals(Algoritmos.recursiveFibonacci(1), 1, 0.5);
		assertEquals(Algoritmos.recursiveFibonacci(6), 13, 0.5);
		assertEquals(Algoritmos.recursiveFibonacci(20), 10946, 0.5);
		
		assertEquals(Algoritmos.iterativeFibonacci(0), 0);
		assertEquals(Algoritmos.iterativeFibonacci(1), 1);
		assertEquals(Algoritmos.iterativeFibonacci(6), 13);
		assertEquals(Algoritmos.iterativeFibonacci(20), 10946, 0.5);
	}

}
