package com.fabio.inventario_rede.controller;

import com.fabio.inventario_rede.model.Dispositivo;
import com.fabio.inventario_rede.model.StatusDispositivo;
import com.fabio.inventario_rede.model.TipoDispositivo;
import com.fabio.inventario_rede.service.DispositivoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/dispositivos")
public class DispositivoController {
    @Autowired
    private DispositivoService service;

    @GetMapping
    public ResponseEntity<List<Dispositivo>> listarTodos() {
        return ResponseEntity.ok(service.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Dispositivo> buscarPorId(@PathVariable Long id){
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @GetMapping("/tipo/{tipo}")
    public ResponseEntity<List<Dispositivo>> buscarPorTipo(@PathVariable TipoDispositivo tipo){
        return ResponseEntity.ok(service.buscarPorTipo(tipo));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<Dispositivo>> buscarPorStatus(@PathVariable StatusDispositivo status){
        return ResponseEntity.ok(service.buscarPorStatus(status));
    }

    @PostMapping
    public ResponseEntity<Dispositivo> cadastrar(@RequestBody @Valid Dispositivo dispositivo){
        return ResponseEntity.status(HttpStatus.CREATED).body(service.cadastrar(dispositivo));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Dispositivo> atualizar(@PathVariable Long id, @RequestBody @Valid Dispositivo dispositivo){
        return ResponseEntity.ok(service.atualizar(id, dispositivo));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id){
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
