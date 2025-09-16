package p3Arboles;

import static org.junit.Assert.*;

import org.junit.jupiter.api.Test;

class BinaryHeapTest {

	@Test
	void BHAddTest() {
		EDBinaryHeap<Integer> bh = new EDBinaryHeap<Integer>(10);
		
		System.out.println("\n\n####### ADD ########");
		bh.add(10);
		bh.add(8);
		bh.add(15);
		bh.add(14);
		bh.add(9);
		bh.add(10);
		
		System.out.println(bh.toString());
	}
	
	@Test
	void BHPollTest() {
		EDBinaryHeap<Integer> bh = new EDBinaryHeap<Integer>(10);
		
		System.out.println("\n\n####### POLL ########");
		bh.add(10);
		bh.add(8);
		bh.add(15);
		bh.add(14);
		bh.add(9);
		bh.add(10);
		System.out.println(bh.toString());
		
		System.out.println("-----> PRIMER POLL: ");
		bh.poll();
		System.out.println(bh.toString());
		
		System.out.println("-----> SEGUNDO POLL: ");
		bh.poll();
		System.out.println(bh.toString());
		
		System.out.println("-----> TERCER POLL: ");
		bh.poll();
		System.out.println(bh.toString());
	}
	
	@Test
	void BHRemoveTest() {
		EDBinaryHeap<Integer> bh = new EDBinaryHeap<Integer>(10);
		
		System.out.println("\n\n####### REMOVE ########");
		bh.add(1);
		bh.add(3);
		bh.add(5);
		bh.add(7);
		bh.add(9);
		bh.add(8);
		System.out.println(bh.toString());
		
		assertFalse(bh.remove(99));
		
		System.out.println("-----> DESPUÉS DE ELIMINAR 3: ");
		assertTrue(bh.remove(3));
		System.out.println(bh.toString());
		
		System.out.println("-----> DESPUÉS DE ELIMINAR 1: ");
		assertTrue(bh.remove(1));
		System.out.println(bh.toString());
		
		System.out.println("-----> DESPUÉS DE ELIMINAR 9: ");
		assertTrue(bh.remove(9));
		System.out.println(bh.toString());
	}
}
