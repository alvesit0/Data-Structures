package recursividad;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.lang.reflect.Method;

/**
 * Clase de métodos empleados para comprobar el correcto funcionamiento
 * de la práctica
 * @author Adrián Alves Morales (UO284288)
 */
public class TestBench {
	/**
	 * Ejecuta un método dado
	 * @param className Nombre de la clase (recursividad.Algoritmos)
	 * @param methodName Nombre del método a ejecutar
	 * @param n Tamaño del problema
	 * @return Valor retornado por el método
	 */
	public static Object testAlgorithm(String className, String methodName, int n){
		try {
			Object obj = Class.forName(className).getDeclaredConstructor().newInstance();
			Method method = obj.getClass().getMethod(methodName, int.class);
			return method.invoke(obj, n);
		} catch(ClassNotFoundException e) {
			System.err.println("Error: La clase no se encuentra");
			e.printStackTrace();
		} catch(NoSuchMethodException e) {
			System.err.println("Error: No existe ese método");
			e.printStackTrace();
		} catch(IllegalAccessException e) {
			System.err.println("Error: No se puede acceder");
			e.printStackTrace();
		} catch(IllegalArgumentException e) {
			System.err.println("Error: Argumentos inválidos");
			e.printStackTrace();
		} catch(Exception e) {
			System.err.println("Error: El error es desconocido");
			e.printStackTrace();
		}
		return null;
				
	}
	
	/**
	 * Ejecuta un método dado, con diferentes tamaños de problema.
	 * Al terminar, guarda los tiempos de cada tamaño en un fichero de nombre dado.
	 * @param output Nombre del fichero de salida. Debería terminar en .csv
	 * @param times Cantidad de veces que se va a ejecutar el método
	 * @param startN Tamaño del problema inicial (inclusivo)
	 * @param endN Tamaño del problema final (exclusivo)
	 * @param className Nombre de la clase (recursividad.Algoritmos)
	 * @param methodName Nombre del método a ejecutar
	 * @throws IOException Si no se ha podido crear el fichero
	 */
	public static void test(String output, int times, int startN, int endN, 
			String className, String methodName) throws IOException {
		FileWriter file = null;
		PrintWriter pw;
		@SuppressWarnings("unused")
		Object result = null;
		try {
			file = new FileWriter(output);
			pw = new PrintWriter(file);
			for (int workLoad = startN; workLoad < endN; workLoad++) {
				long startTime = System.currentTimeMillis();
				for (int time = 0; time < times; time++) {
					result = testAlgorithm(className, methodName, workLoad);
				}
				long finalTime = System.currentTimeMillis();
//				System.out.println("Workload: " + workLoad + ", Result: " + result 
//						+ ", Elapsed time: " + ((finalTime - startTime) / times));
				pw.println(workLoad + ";" + ((finalTime - startTime) / times));
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			if (file != null) {
				file.close();
			}
		}
	}

}
