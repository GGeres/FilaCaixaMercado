package controller;

import lib.gjgeres.filasGen.Fila;
import model.Cliente;

public class OpController {
	public void caixa(Fila<Cliente> fila) {
		if(fila.isEmpty()) {
			System.out.println("A Fila de clientes está vazia.");
			return;
		}
		
		System.out.println("Processando compras dos clientes na fila:");
		
		//Loop para processar a fila até esvaziar
		while(!fila.isEmpty()) {
			try {
				Cliente cliente = fila.remove();
				//Calcula o valor total da compra
				float valorTotal = cliente.getQtdPecas() * cliente.getValorPecas();
				
				//Exibe o nome do cliente e o valor total
				System.out.println("Cliente: "+cliente.getNome()+"|| Valor Total: R$ "+valorTotal);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}			
		}
	}
}
