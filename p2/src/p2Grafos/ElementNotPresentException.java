package p2Grafos;

/**
 * @author Adrián Alves Morales (UO284288)
 * @version 2024-25
 */
public class ElementNotPresentException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	public ElementNotPresentException(Object element) {
		super("Element " + element + " is not present in the current structure.");
	}

	public ElementNotPresentException(String message) {
		super(message);
	}

}
