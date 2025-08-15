package com.ntt.order.controller;

import com.ntt.order.model.ItemPedido;
import com.ntt.order.model.Pedido;
import com.ntt.order.service.PedidoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    private final PedidoService service;

    public PedidoController(PedidoService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Pedido> criar(@Valid @RequestBody List<ItemPedido> itens) {
        return ResponseEntity.ok(service.criarPedido(itens));
    }

    @GetMapping
    public List<Pedido> listar() {
        return service.listar();
    }
}
