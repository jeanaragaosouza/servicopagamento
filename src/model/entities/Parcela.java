package model.entities;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Parcela {
	
	private LocalDate dataVencimento;
	private double quantia;
	
	private static DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
	
	public Parcela(LocalDate dataVencimento, double quantia) {
		super();
		this.dataVencimento = dataVencimento;
		this.quantia = quantia;
	}

	public LocalDate getDataVencimento() {
		return dataVencimento;
	}

	public void setDataVencimento(LocalDate dataVencimento) {
		this.dataVencimento = dataVencimento;
	}

	public double getQuantia() {
		return quantia;
	}

	public void setQuantia(double quantia) {
		this.quantia = quantia;
	}

	@Override
	public String toString() {
		return dataVencimento.format(fmt) + " - " + String.format("%.2f", quantia);
	}
	
	
	
}
