package br_nando.book_service_teste.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import io.github.resilience4j.retry.annotation.Retry;

@RestController
@RequestMapping("book-service")
public class CicuitBreakTest {
	
	private Logger logger = LoggerFactory.getLogger(CicuitBreakTest.class);

	@GetMapping("/cb")
	@Retry(name = "default", fallbackMethod = "emCasoDeErro")
	public String testeCircuitBreaker() {
		logger.info("Requisição recebida");
		var response = new RestTemplate()
		.getForEntity("http://localhost:9501/cb", String.class);
		//return "Circuit Breaker Ok";
		return response.getBody();
	}
	
	public String emCasoDeErro(Exception ex) {
		return "fallbackMethod - Serviço Indisponível";
	}
	
}
