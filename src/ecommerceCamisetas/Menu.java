package ecommerceCamisetas;

import java.util.Scanner;
import ecommerceCamisetas.controller.CamisetaController;
import ecommerceCamisetas.model.CamisetaPersonalizada;

public class Menu {

	public static void main(String[] args) {

		Scanner leia = new Scanner(System.in);
		CamisetaController camisetas = new CamisetaController();

		int opcao;

		while (true) {

			System.out.println("*****************************************************");
			System.out.println("                                                     ");
			System.out.println("             LOJA CAMISETAS PERSONALIZADAS              ");
			System.out.println("                                                     ");
			System.out.println("*****************************************************");
			System.out.println("                                                     ");
			System.out.println("            1 - CADASTRE A CAMISETA DESEJADA                          ");
			System.out.println("            2 - LISTE TODAS AS CAMISETAS DISPONÍVEIS              ");
			System.out.println("            3 - ATUALIZE AS CAMISETAS JÁ CADASTRADAS          ");
			System.out.println("            4 - EXCLUA ALGUMA OPÇÃO DE CAMISETA            ");
			System.out.println("            5 - FILTRAR CAMISETAS POR TAMANHO                                        ");
			System.out.println("            6 - SAIR                                         ");
			System.out.println("                                                     ");
			System.out.println("*****************************************************");
			System.out.println(" ENTRE COM A OPÇÃO DESEJADA:                         ");
			System.out.println("                                                     ");

			opcao = leia.nextInt();
			leia.nextLine();

			if (opcao == 6) {
				System.out.println("\nLOJA CAMISETAS PERSONALIZADAS, AQUI A SUA IDEIA VIRA REALIDADE!");
				sobre();
				leia.close();
				System.exit(0);
			}
			switch (opcao) {
			case 1:

				System.out.println("Cadastrar Camiseta\n");
			

				System.out.println("Modelo: ");
				String modelo = leia.nextLine();

				System.out.println("Tamanho: ");
				String tamanho = leia.nextLine();

				System.out.println("Preço: ");
				float preco = leia.nextFloat();
				 leia.nextLine();

				System.out.println("Estampa: ");
				String estampa = leia.nextLine();

				camisetas.cadastrar(new CamisetaPersonalizada(camisetas.gerarNumero(), modelo, tamanho, preco, estampa));

				keyPress(leia);
				break;

			case 2:
				System.out.println("Listar todas as camisetas cadastradas: \n\n");
			    camisetas.listarTodas();
			    System.out.println("\nTotal de camisetas cadastradas: "
			            + camisetas.quantidadeCamisetas());
			    keyPress(leia);
			    break;
			case 3:
				System.out.println("Atualize as camisetas já cadastradas\n\n");

				System.out.println("Digite o ID da camiseta: ");
				int id = leia.nextInt();
				leia.nextLine();

				System.out.println("Novo modelo: ");
				String novoModelo = leia.nextLine();

				System.out.println("Novo tamanho: ");
				String novoTamanho = leia.nextLine();

				System.out.println("Novo preço: ");
				float novoPreco = leia.nextFloat();
				leia.nextLine();

				System.out.println("Nova estampa: ");
				String novaEstampa = leia.nextLine();

				camisetas.atualizar(new CamisetaPersonalizada(id, novoModelo, novoTamanho, novoPreco, novaEstampa));
				keyPress(leia);
				break;

			case 4:
				System.out.println("Exclua alguma opção de camiseta\n\n");

				System.out.println("Digite o ID da camiseta: ");
				int idDelete = leia.nextInt();
				leia.nextLine();

				camisetas.deletar(idDelete);
				keyPress(leia);
				break;
			case 5:

			    System.out.println("Filtrar camisetas por tamanho\n");

			    System.out.println("Digite o tamanho desejado:");
			    System.out.println("P / M / G / GG");
			    String tamanhoFiltro = leia.nextLine();

			    camisetas.filtrarPorTamanho(tamanhoFiltro);

			    keyPress(leia);
			    break;

			default:
				System.out.println("\nOpção Inválida!\n");
				keyPress(leia);
				break;
			}

		}

	}

	public static void sobre() {
		System.out.println("\n*********************************************************");
		System.out.println("Projeto Desenvolvido por: Iohana Maria ");
		System.out.println("iohanamaria040@gmail.com");
		System.out.println("https://github.com/Iohana03");
		System.out.println("*********************************************************");
	}

	public static void keyPress(Scanner leia) {
		System.out.println("\nPressione ENTER para continuar...");
		leia.nextLine();
	}

}
