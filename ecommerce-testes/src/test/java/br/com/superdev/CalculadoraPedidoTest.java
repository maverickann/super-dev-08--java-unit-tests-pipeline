package br.com.superdev;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalculadoraPedidoTest {
    @Test
    void deveCalcularSubtotalTestQuandoPrecoDezEQuantidadeTres(){
        //o que são tres AAA  no testes?
    //arrange:preparar e organizar o cenario de teste calculadora
        CaculadoraPedido calculadora=new CaculadoraPedido();
        double subtotal= calculadora.calcularSubtotal(10.00,3);

        assertEquals(30.00,subtotal,0.001);
    }

}
