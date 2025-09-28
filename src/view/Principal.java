package view;

import java.util.Random;



import controller.OpController;
import lib.gjgeres.filasGen.Fila;
import model.Cliente;

public class Principal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Fila <Cliente> filaCliente = new Fila<>();
		
		Random random = new Random();
		//Insere 20 clientes na fila com características aleatórias
		for(int i = 1; i <= 20; i++) {
			String nome = "Cliente "+ i;
			//String nome = JOptionPane.showInputDialog("Insira o nome do Cliente.");
			//Qtd de peças entre 20 e 50
			int qtd = random.nextInt(31) + 20;
			// Valor das peças entre 5 e 100
			float valor = 5.0f + random.nextFloat() * 95.0f;
			
			Cliente cliente = new Cliente(nome, qtd, valor);
			filaCliente.insert(cliente);
		}
		
		// --- DEBUG: VERIFIQUE O TAMANHO DA FILA ---
        System.out.println("Tamanho da Fila antes de chamar o controlador: " + filaCliente.size()); 
        // ------------------------------------------
		
		//Cria uma instancia do controlador
		OpController control = new OpController();
		
		//Chama o método caixa, passando a fila populada
		control.caixa(filaCliente);
	}

}
