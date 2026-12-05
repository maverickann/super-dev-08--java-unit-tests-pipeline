package br.com.superdev;

public class CaculadoraPedido {

    public double calcularSubtotal(double precoUnitario,int quantidade){
        double subtotal=precoUnitario * quantidade;
        //arredonda para duas casas decimais
        return Math.round(subtotal * 100)/100.0;
    }
}
