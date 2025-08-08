package model.entities;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Scanner;

import model.servicos.ServicoContrato;
import model.servicos.ServicoPayPal;

public class Principal {

	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		
		System.out.println("Entre com os dados do Contrato: ");
		System.out.println("Número: ");
		int numero = sc.nextInt();
		System.out.println("Data (dd/MM/yyyy): ");
		LocalDate data = LocalDate.parse(sc.next(), fmt);
		System.out.println("Valor do Contrato: ");
		double valorTotal = sc.nextDouble();
		
		
		Contrato contrato = new Contrato(numero, data, valorTotal);
		
		System.out.println("Entre com a quantidade de parcelas: ");
		int n = sc.nextInt();
		
		ServicoContrato servicoContrato = new ServicoContrato(new ServicoPayPal()); 
	
		servicoContrato.processarContrato(contrato, n);
		
		System.out.println("Parcelas: ");
		for(Parcela parcela : contrato.getParcela()) {
			System.out.println(parcela);
		}
		
		
		sc.close();
		}

		
	}


