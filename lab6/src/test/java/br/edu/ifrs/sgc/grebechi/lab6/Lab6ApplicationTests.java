package br.edu.ifrs.sgc.grebechi.lab6;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class Lab6ApplicationTests {

	@Test
	void contextLoads() {
		// Esta linha vai forçar o teste a falhar de propósito
		Assertions.assertEquals(1, 2, "Forçando falha para o Passo 8 do Lab de SGC");
	}

}