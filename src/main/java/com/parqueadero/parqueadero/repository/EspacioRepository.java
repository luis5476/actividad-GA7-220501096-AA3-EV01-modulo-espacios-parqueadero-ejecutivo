package com.parqueadero.parqueadero.repository;

import com.parqueadero.parqueadero.entity.Espacio;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EspacioRepository extends JpaRepository<Espacio, Integer> {
}
