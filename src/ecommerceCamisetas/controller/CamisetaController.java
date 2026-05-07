package ecommerceCamisetas.controller;
import java.util.ArrayList;
import ecommerceCamisetas.model.Camiseta;
import ecommerceCamisetas.Repository.CamisetaRepository;

public class CamisetaController implements CamisetaRepository {

	private ArrayList<Camiseta> listaCamisetas = new ArrayList<Camiseta>();

    int numero = 0;

    @Override
    public void procurarPorNumero(int id) {

        var camiseta = buscarNaCollection(id);

        if (camiseta != null)
            camiseta.visualizar();
        else
            System.out.println("A camiseta não foi encontrada!");

    }

    @Override
    public void listarTodas() {

        for (var camiseta : listaCamisetas) {
            camiseta.visualizar();
        }

    }

    @Override
    public void cadastrar(Camiseta camiseta) {

        listaCamisetas.add(camiseta);
        System.out.println("A camiseta foi cadastrada com sucesso!");

    }

    @Override
    public void atualizar(Camiseta camiseta) {

        var buscaCamiseta = buscarNaCollection(camiseta.getId());

        if (buscaCamiseta != null) {

            listaCamisetas.set(listaCamisetas.indexOf(buscaCamiseta), camiseta);

            System.out.println("A camiseta foi atualizada com sucesso!");

        } else
            System.out.println("A camiseta não foi encontrada!");

    }

    @Override
    public void deletar(int id) {

        var camiseta = buscarNaCollection(id);

        if (camiseta != null) {
            listaCamisetas.remove(camiseta);
            System.out.println("A camiseta foi deletada com sucesso!");
        } else
            System.out.println("A camiseta não foi encontrada!");

    }

    public int gerarNumero() {
        return ++ numero;
    }

    public Camiseta buscarNaCollection(int id) {

        for (var camiseta : listaCamisetas) {
            if (camiseta.getId() == id)
                return camiseta;
        }

        return null;
    }
    public int quantidadeCamisetas() {
        return listaCamisetas.size();
    }
    
    public void filtrarPorTamanho(String tamanho) {

        boolean encontrada = false;

        for (var camiseta : listaCamisetas) {

            if (camiseta.getTamanho().equalsIgnoreCase(tamanho)) {

                camiseta.visualizar();
                encontrada = true;
            }
        }

        if (!encontrada) {
            System.out.println("Nenhuma camiseta encontrada nesse tamanho.");
        }
    }

}

