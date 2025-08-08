package model.servicos;

import java.time.LocalDate;

import model.entities.Contrato;
import model.entities.Parcela;
import model.interfaces.ServicoPagamentoOnline;

public class ServicoContrato {
	private ServicoPagamentoOnline servicoPagamentoOnline;

	
	public ServicoContrato(ServicoPagamentoOnline servicoPagamentoOnline) {
		this.servicoPagamentoOnline = servicoPagamentoOnline;
	}
		
	public void processarContrato(Contrato contrato, int meses) {
		double parcelaBasica = contrato.getValorTotal() / meses;
		for(int i = 1; i <= meses; i++) {
			LocalDate vecimentoParcela = contrato.getData().plusMonths(i);
			double juros = servicoPagamentoOnline.juros(parcelaBasica, i); 
			double taxa = servicoPagamentoOnline.taxaPagamento(parcelaBasica + juros);
			double parcela = parcelaBasica + juros + taxa;
			
			contrato.getParcela().add(new Parcela(vecimentoParcela, parcela));
			
		}
		
		
	}
	

}
