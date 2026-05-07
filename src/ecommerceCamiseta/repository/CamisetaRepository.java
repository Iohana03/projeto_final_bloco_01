package ecommerceCamiseta.repository;
import ecommerceCamisetas.model.Camiseta;

public interface CamisetaRepository {
	
	public void procurarPorNumero(int id);
	
	public void listarTodas();
	
	public void cadastrar (Camiseta camiseta);
	
	public void atualizar (Camiseta camiseta);
	
	public void deletar (int id);

}
