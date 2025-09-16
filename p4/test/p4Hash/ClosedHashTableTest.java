package p4Hash;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class ClosedHashTableTest {

	@Test
	void addTest() {

		// h.add(-7) -> fHash(-7) = 0
		// -> va en la posición 0
		// h.add(0) -> fHash(0) = 0
		// -> esta ocupado, se usa la función de exploración
		// -> fExploracion(0, iteracion (=1)) = 1 (0 + 1 = 1)
		// h.add(9) -> fHash(9) = 2
		// h.add(7) -> fHash(7) = 0
		// -> fExploracion(7, 1)
		// -> fExploracion(7, 2)
		// -> fExploracion(7, 3) -> me sirve
		// h.add(-8) -> fHash(-8) = 6
		// h.add(6) -> fHash(6) = 6
		// h.add(-5) -> fHash(-5) = 2
		// h.add(3) -> fHash(3) = 3 (NO CABE)

		fail("Not yet implemented");
	}

}
