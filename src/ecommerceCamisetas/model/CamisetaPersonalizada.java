package ecommerceCamisetas.model;

public class CamisetaPersonalizada extends Camiseta {
	
	private String estampa;
	
	 public CamisetaPersonalizada(int id, String modelo, String tamanho, float preco, String estampa) {
	        super(id, modelo, tamanho, preco);
	        this.estampa = estampa;
	    }
	
	 public String getEstampa() {
		 
		 return estampa;
	 }
	 
	 public void setEstampa (String estmpa) {
		 
		 this.estampa = estampa;
	 }
	 
	 
	 
	@Override
    public void visualizar() {

        System.out.println("********************************");
        System.out.println("Dados da Camiseta");
        System.out.println("********************************");
        System.out.println("ID: " + this.getId());
        System.out.println("Modelo: " + this.getModelo());
        System.out.println("Tamanho: " + this.getTamanho());
        System.out.println("Preço: " + this.getPreco());
        System.out.println("Estampa: " + this.estampa);
    }

}
