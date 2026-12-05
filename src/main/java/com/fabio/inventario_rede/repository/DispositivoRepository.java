package com.fabio.inventario_rede.repository;

import com.fabio.inventario_rede.model.Dispositivo;
import org.springframework.data.jpa.repository.JpaRepository;
import com.fabio.inventario_rede.model.StatusDispositivo;
import com.fabio.inventario_rede.model.TipoDispositivo;
import java.util.List;

public interface DispositivoRepository extends JpaRepository<Dispositivo, Long> {
    List<Dispositivo> findByTipo(TipoDispositivo tipo);
    List<Dispositivo> findByStatus(StatusDispositivo status);
}