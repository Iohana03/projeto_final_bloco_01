package ecommerceCamisetas;

import java.util.Scanner;


public class Menu {

	public static void main(String[] args) {
		
		Scanner leia = new Scanner (System.in);
		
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
			System.out.println("            5 - SAIR                                          ");
			System.out.println("                                                     ");
			System.out.println("*****************************************************");
			System.out.println(" ENTRE COM A OPÇÃO DESEJADA:                         ");
			System.out.println("                                                     ");

			opcao = leia.nextInt();
			
			if (opcao == 5) {
				System.out.println("\nLOJA CAMISETAS PERSONALIZADAS, AQUI A SUA IDEIA VIRA REALIDADE!");
				sobre();
                 leia.close();
				System.exit(0);
			}
			switch (opcao) {
			case 1:
				System.out.println("Cadastre a camiseta desejada\n\n");
			
				break;
			case 2:
				System.out.println("Listar todas as camisetas cadastradas\n\n");
				
				break;
			case 3:
				System.out.println("Atualize as camisetas já cadastradas\n\n");
			
				break;
			case 4:
				System.out.println("Exclua alguma opção de camiseta\n\n");
				
				break;
			default:
				System.out.println("\nOpção Inválida!\n");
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
	
	}

