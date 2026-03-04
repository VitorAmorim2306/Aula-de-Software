package TestesAppCalculadora;

import static org.junit.Assert.*;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import FontesAppCalculadora.CalculadoraAritmetica;

public class CalculadoraAritmeticaTeste {

	private double resultadoReal = 0;
	private double resultadoEsperado;
	private static int contador = 0;
	String nomeTeste;
	
	@Before
	public void preparaTeste() {
		contador = contador + 1;
		System.out.println("Iniciando  o teste numero: ");
		System.out.println(contador);
	}
	
	@After
	public void encerraTeste() {
		System.out.println(nomeTeste);
		System.out.println("-- Resultado --");
		System.out.println(resultadoReal);
	}
	
	@Test
	public void testeSomar2com3() {
		nomeTeste = "Teste de soma de 2 com 3";
		resultadoEsperado = 5;
		
		CalculadoraAritmetica calculadora = new CalculadoraAritmetica();
		resultadoReal = calculadora.somar(2, 3);
		
		assertEquals(resultadoEsperado, resultadoReal, 0);
	}
	
	@Test
	public void testeMultiplicar5com50() {
		nomeTeste = "Teste de multiplicacao de 5 com 50";
		
		resultadoEsperado = 250;
		
		CalculadoraAritmetica calculadora = new CalculadoraAritmetica();
		resultadoReal = calculadora.multiplicar(5, 50);
		
		assertEquals(resultadoEsperado, resultadoReal, 0);
	}
	
	@Test
	public void testeSubtrair5com3() {
		nomeTeste = "Teste de subtrair 5 com 3";
		
		resultadoEsperado = 2;
		
		CalculadoraAritmetica calculadora = new CalculadoraAritmetica();
		resultadoReal = calculadora.subtrair(5, 3);
		
		assertEquals(resultadoEsperado, resultadoReal, 0);
	}
	
	@Test
	public void testeDivisao3com7() {
		nomeTeste = "Teste de divisao de 3 com 7";
		
		resultadoEsperado = 0.4285;
		
		CalculadoraAritmetica calculadora = new CalculadoraAritmetica();
		resultadoReal = calculadora.dividir(3, 7);
		
		assertEquals(resultadoEsperado, resultadoReal, 0.0001);
	}

}
