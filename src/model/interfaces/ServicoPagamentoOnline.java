package model.interfaces;

public interface ServicoPagamentoOnline {
	
	public double taxaPagamento(double quantia);
	public double juros(double quantia, int meses);

}
	
