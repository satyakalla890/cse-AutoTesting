package cseDemo.cseJenkins1;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class cseAddTest {
	cseAdd c = new cseAdd();
	@Test
	void cseTest(){
		int result = c.add(2, 3);
		assertEquals(5, result);
	}
	@Test
	void cseTest2() {
		int result = c.add(3, 5);
		assertEquals(15, result);
	}
}
