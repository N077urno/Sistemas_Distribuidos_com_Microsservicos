package br_nando.book_service_teste.model;

import java.io.Serializable;
import java.util.Date;
import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;

@Entity
@JsonIgnoreProperties("hibernateLazyInitializer")
public class Book implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id; // índice do banco de de dados
	
	@Column(name = "author", nullable=false, length=180)
	private String author; // nome do autor
	
	@Column(nullable=false, length=250)
	private String title; // título do livro
	
	@Column(name = "launch_date", nullable=false)
	@Temporal(TemporalType.DATE)
	private Date launchData; // data de lançamento do livro
	
	@Column(nullable=false)
	private Double price; // preço do livro em dólares
	
	private String currency; //moeda
	
	private String environment; // porta da instância que fez a requisição
	
	public Book() {
	}

	public Book(Long id, String author, String title, Date launchData, Double price, String currency,
			String environment) {
		this.id = id;
		this.author = author;
		this.title = title;
		this.launchData = launchData;
		this.price = price;
		this.currency = currency;
		this.environment = environment;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getAuthor() {
		return author;
	}

	public void setAuthor(String author) {
		this.author = author;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public Date getLaunchData() {
		return launchData;
	}

	public void setLaunchData(Date launchData) {
		this.launchData = launchData;
	}

	public Double getPrice() {
		return price;
	}

	public void setPrice(Double price) {
		this.price = price;
	}

	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	public String getEnvironment() {
		return environment;
	}

	public void setEnvironment(String environment) {
		this.environment = environment;
	}

	@Override
	public int hashCode() {
		return Objects.hash(author, currency, environment, id, launchData, price, title);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Book other = (Book) obj;
		return Objects.equals(author, other.author) && Objects.equals(currency, other.currency)
				&& Objects.equals(environment, other.environment) && Objects.equals(id, other.id)
				&& Objects.equals(launchData, other.launchData) && Objects.equals(price, other.price)
				&& Objects.equals(title, other.title);
	}
	
	
	
	
}
