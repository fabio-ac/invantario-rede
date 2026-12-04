package com.fabio.inventario_rede.repository;

import com.fabio.inventario_rede.model.Dispositivo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DispositivoRepository extends JpaRepository<Dispositivo, Long> {
}