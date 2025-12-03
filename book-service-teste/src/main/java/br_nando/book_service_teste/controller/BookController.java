package br_nando.book_service_teste.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br_nando.book_service_teste.model.Book;
import br_nando.book_service_teste.proxy.CambioProxy;
import br_nando.book_service_teste.repository.BookRepository;

@RestController
@RequestMapping("book-service")
public class BookController {
	
	@Autowired
	private Environment environment;
	
	@Autowired
	private BookRepository repository;
	
	@Autowired
	private CambioProxy proxy;


	@GetMapping(value = "/{id}/{currency}")
	public Book findBook(
			@PathVariable("id") Long id,
			@PathVariable("currency") String currency
			) {
		
		var book = repository.findById(id)
		        .orElseThrow(() -> new RuntimeException("Book not Found")); 
 		
		var cambio = proxy.getCambio(book.getPrice(), "USD", currency);
		
		var port = environment.getProperty("local.server.port");
		//book.setEnvironment(port);
		book.setEnvironment("Book port: "+port+" Cambio port: "+cambio.getEnvironment());
				
		book.setPrice(cambio.getConvertedValue());
		
		return book;
		//return new Book(1L, "nando", "Sistemas Distribuidos",
		//		new Date(), 1D, "tes",port);
	}
	
	/* Código antigo
	 * 
	 @GetMapping(value = "/{id}/{currency}")
	public Book findBook(
			@PathVariable("id") Long id,
			@PathVariable("currency") String currency
			) {
		
		var book = repository.findById(id)
		        .orElseThrow(() -> new RuntimeException("Book not Found")); 
 		
		HashMap<String,String> params = new HashMap<>();
		params.put("amount", book.getPrice().toString());
		params.put("from", "USD");
		params.put("to", currency);

		var response =  new RestTemplate().getForEntity("http://localhost:8001/cambio-service/{amount}/{from}/{to}",Cambio.class,params);
		
		var port = environment.getProperty("local.server.port");
		book.setEnvironment(port);
		
		var cambio = response.getBody();
		book.setPrice(cambio.getConvertedValue());
		
		return book;
		//return new Book(1L, "nando", "Sistemas Distribuidos",
		//		new Date(), 1D, "tes",port);
	} 
	 */
	
	
}
