package model;

public class Cliente {
	private String nome;
	private int qtdPecas;
	private float valorPecas;
	
	public Cliente(String nome, int qtdPecas, float valorPecas) {
		this.nome = nome;
		this.qtdPecas = qtdPecas;
		this.valorPecas = valorPecas;
	}
	
	
	public String getNome() {
		return nome;
	}
	
	public int getQtdPecas() {
		return qtdPecas;
	}
	
	public float getValorPecas() {
		return valorPecas;
	}
	
	@Override
    public String toString() {
        return "Cliente{" +
                "nome='" + nome + '\'' +
                ", quantidadePecas=" + qtdPecas +
                ", valorPecas=" + valorPecas +
                '}';
    }
}
