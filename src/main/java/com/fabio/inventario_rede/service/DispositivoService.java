package com.fabio.inventario_rede.service;

import com.fabio.inventario_rede.exception.DispositivoNotFoundException;
import com.fabio.inventario_rede.model.Dispositivo;
import com.fabio.inventario_rede.model.StatusDispositivo;
import com.fabio.inventario_rede.model.TipoDispositivo;
import com.fabio.inventario_rede.repository.DispositivoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DispositivoService {
    @Autowired
    private DispositivoRepository repository;

    public List<Dispositivo> listarTodos(){
        return repository.findAll();
    }
    public Dispositivo buscarPorId(Long id){
        return repository.findById(id)
                .orElseThrow(() -> new DispositivoNotFoundException("Dispositivo não encontrado com id: " + id));
    }
    public List<Dispositivo> buscarPorTipo(TipoDispositivo tipo){
        return repository.findByTipo(tipo);
    }
    public List<Dispositivo> buscarPorStatus(StatusDispositivo status){
        return repository.findByStatus(status);
    }
    public Dispositivo cadastrar(Dispositivo dispositivo){
        return repository.save(dispositivo);
    }
    public Dispositivo atualizar(Long id, Dispositivo dispositivo){
        buscarPorId(id);
        dispositivo.setId(id);
        return repository.save(dispositivo);
    }
    public void deletar(Long id){
        buscarPorId(id);
        repository.deleteById(id);
    }


}
