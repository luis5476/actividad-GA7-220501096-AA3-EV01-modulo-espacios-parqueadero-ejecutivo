package com.parqueadero.parqueadero.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.parqueadero.parqueadero.entity.Espacio;

public interface EspacioRepository extends JpaRepository<Espacio, Long> {
}
