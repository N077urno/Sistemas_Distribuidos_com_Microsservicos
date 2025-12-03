package br_nando.cambio_service_teste.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br_nando.cambio_service_teste.model.Cambio;

public interface CambioRepository extends JpaRepository<Cambio, Long> {

	public Cambio findByFromAndTo(String from, String to);
}
