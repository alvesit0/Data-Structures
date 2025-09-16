package recursividad;

/**
 * Clase que contiene los métodos a incluir en la práctica 1
 * @author Adrián Alves Morales (UO284288)
 */
public class Algoritmos {

	// Tiempo de espera al ejecutar doNothing()
	private static final int SLEEP_TIME = 250;

	/**
	 * Cálculo del factorial recursivo
	 * @param n Número a calcular
	 * @return Resultado del cálculo
	 */
	public static double recursiveFactorial(int n) {
		doNothing();
		if (n == 0)
			return 1;
		return recursiveFactorial(n - 1) * n;
	}

	/**
	 * Cálculo del factorial iterativo
	 * Complejidad O(n)
	 * @param n Número a calcular
	 * @return Resultado del cálculo
	 */
	public static double iterativeFactorial(int n) {
		double temp = 1;
		int i = 0;
		while (i < n) {
			temp += temp * i;
			i++;
		}
		return temp;
	}

	/**
	 * Cálculo de fibonacci recursivo
	 * Complejidad O(2^n)
	 * @param n Tamaño a calcular
	 * @return Resultado del cálculo
	 */
	public static double recursiveFibonacci(int n) {
		if (n == 0 || n == 1) return 1;
		return recursiveFibonacci(n - 2) + recursiveFibonacci(n - 1);
	}
	
	/**
	 * Cálculo de fibonacci iterativo
	 * @param n Tamaño a calcular
	 * @return Resultado del cálculo
	 */
	public static int iterativeFibonacci(int n) {
		if (n == 0 || n == 1) return n;
		int num = 1;
		int preNum = 1;
		for (int i = 2; i < n + 1; i++) {
			int temp = num;
			num += preNum;
			preNum = temp;
		}
		return num;
	}
	
	/**
	 * Potencia recursiva en cualquier base
	 * @param n Exponente
	 * @param base Base 
	 * @return Resultado del cálculo
	 */
	public static double recursivePowAny(int n, int base) {
		if (n == 0)
			return 1;
		else
			return base * recursivePowAny(n - 1, base);
	}

	/**
	 * Potencia recursiva en base 2
	 * @param n Exponente
	 * @return Resultado del cálculo
	 */
	public static double pow(int n) {
		return recursivePowAny(n, 2);
	}

	/**
	 * Potencia iterativa en cualquier base
	 * @param n Exponente
	 * @param base Base
	 * @return Resultado del cálculo
	 */
	public static double iterativePow(int n, int base) {
		double temp = 1;
		int i = 0;
		while (i < n) {
			temp *= base;
			i++;
		}
		return temp;
	}

	/**
	 * Método vacío de complejidad lineal O(n)
	 * @param n Tamaño a calcular
	 */
	public static void lineal(int n) {
		for (int i = 0; i < n; i++)
			doNothing();
	}

	/**
	 * Método vacío de complejidad cuadrática O(n^2)
	 * @param n Tamaño a calcular
	 */
	public static void quadratic(int n) {
		for (int i = 0; i < n * n; i++)
			doNothing();
	}

	/**
	 * Método vacío de complejidad cúbica O(n^3)
	 * @param n Tamaño a calcular
	 */
	public static void cubic(int n) {
		for (int i = 0; i < n * n * n; i++)
			doNothing();
	}

	/**
	 * Método vacío de complejidad logarítmica O(logn)
	 * @param n Tamaño a calcular
	 */
	public static void logarithmic(int n) {
		for (int i = 1; i <= n; i *= 2)
			doNothing();
	}

	/**
	 * Método que duerme el hilo principal durante SLEEP_TIME milisegundos
	 */
	public static void doNothing() {
		try {
			Thread.sleep(SLEEP_TIME);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}
	
	/**
	 * Potencia recursiva en base 2
	 * Complejidad O(n)
	 * @param exponent Exponente
	 * @return Resultado del cálculo
	 */
	public static long recursivePow(int exponent) {
		if (exponent == 0)
			return 1;
		return 2 * recursivePow(exponent - 1);
	}
	
	/**
	 * Potencia recursiva en base 2
	 * Complejidad O(2^n)
	 * @param exponent Exponente
	 * @return Resultado del cálculo
	 */
	public static long recursivePow1(int exponent) {
		doNothing();
		if (exponent == 0)
			return 1;
		return recursivePow1(exponent - 1) + recursivePow1(exponent - 1);
	}
	
	/**
	 * Potencia recursiva en base 2
	 * Complejidad O(n)
	 * @param exponent Exponente
	 * @return Resultado del cálculo
	 */
	public static long recursivePow2(int exponent) {
		doNothing();
		if (exponent == 0)
			return 1;
		if (exponent % 2 == 0)
			return (recursivePow2(exponent / 2) * recursivePow2(exponent / 2));
		else
			return (recursivePow2(exponent / 2) * recursivePow2(exponent / 2) * 2);
	}
	
	/**
	 * Potencia recursiva en base 2
	 * Complejidad O(logn)
	 * @param exponent Exponente
	 * @return Resultado del cálculo
	 */
	public static long recursivePow3(int exponent) {
		doNothing();
		if (exponent == 0)
			return 1;
		long result = recursivePow3(exponent / 2);
		if (exponent % 2 == 0)
			return (result * result);
		else
			return (result * result * 2);
	}
}
