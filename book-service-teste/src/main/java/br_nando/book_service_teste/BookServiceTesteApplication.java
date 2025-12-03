package br_nando.book_service_teste;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class BookServiceTesteApplication {

	public static void main(String[] args) {
		SpringApplication.run(BookServiceTesteApplication.class, args);
	}

}
