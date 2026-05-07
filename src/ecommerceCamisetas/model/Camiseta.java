 package ecommerceCamisetas.model;

public abstract class Camiseta {
	
	private int id;
	private String modelo;
	private String tamanho;
	private float preco;
	
	 public Camiseta(int id, String modelo, String tamanho, float preco) {
	        this.id = id;
	        this.modelo = modelo;
	        this.tamanho = tamanho;
	        this.preco = preco;
	    }

	 public int getId() {
		 return id;
	 }

	 public void setId(int id) {
		 this.id = id;
	 }

	 public String getModelo() {
		 return modelo;
	 }

	 public void setModelo(String modelo) {
		 this.modelo = modelo;
	 }

	 public String getTamanho() {
		 return tamanho;
	 }

	 public void setTamanho(String tamanho) {
		 this.tamanho = tamanho;
	 }

	 public float getPreco() {
		 return preco;
	 }

	 public void setPreco(float preco) {
		 this.preco = preco;
	 }
	 public abstract void visualizar();

}

