package br_nando.cambio_service_teste.service;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class ConversorCurrency {

	public static Double convertToCurrency(double value, double factor) {
		BigDecimal total;
		total = BigDecimal.valueOf(value*factor);
		
		total = total.setScale(2,RoundingMode.CEILING);
		return total.doubleValue();
	}
}
