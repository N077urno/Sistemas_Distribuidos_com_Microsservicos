package br_nando.cambio_service_teste.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br_nando.cambio_service_teste.model.Cambio;
import br_nando.cambio_service_teste.repository.CambioRepository;
import br_nando.cambio_service_teste.service.ConversorCurrency;

@RestController
@RequestMapping("cambio-service")
public class CambioController {
	
	@Autowired
	private Environment environment;
	
	@Autowired
	private CambioRepository repository;

	@GetMapping(value = "/{amount}/{from}/{to}")
	public Cambio getCambio(
			@PathVariable("amount") Double amount,
			@PathVariable("from") String from,
			@PathVariable("to") String to
			) {
		
		var cambio = repository.findByFromAndTo(from, to);
		
		if(cambio == null) {
				throw new RuntimeException("Currency Unsupported");
		}
		
		var port = environment.getProperty("local.server.port");	
		cambio.setEnvironment(port);
		
		Double value = ConversorCurrency.convertToCurrency(
				amount,
                cambio.getConversionFactor()
                );
		cambio.setConvertedValue(value);
		
		//return new Cambio(1L,from,to,1D,1D,port);
		return cambio;
	}
}
