package com.ntt.order.service;

import com.ntt.order.dto.ProdutoDTO;
import com.ntt.order.model.ItemPedido;
import com.ntt.order.model.Pedido;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class PedidoService {

    private final RestTemplate restTemplate;
    private final AtomicLong seq = new AtomicLong(1);
    private final Map<Long, Pedido> memoria = new LinkedHashMap<>();

    public PedidoService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public Pedido criarPedido(List<ItemPedido> itens) {
        // enriquece itens com nome e preço consultando product-service via Eureka
        for (ItemPedido item : itens) {
            ProdutoDTO prod = restTemplate.getForObject("http://product-service/produtos/{id}", ProdutoDTO.class, item.getProdutoId());
            if (prod == null) throw new RuntimeException("Produto não encontrado: " + item.getProdutoId());
            item.setPrecoUnitario(prod.getPreco());
            item.setNomeProduto(prod.getNome());
        }
        Pedido p = new Pedido();
        p.setId(seq.getAndIncrement());
        p.setItens(itens);
        BigDecimal total = itens.stream()
                .map(i -> i.getPrecoUnitario().multiply(new BigDecimal(i.getQuantidade())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        p.setTotal(total);
        memoria.put(p.getId(), p);
        return p;
    }

    public List<Pedido> listar() {
        return new ArrayList<>(memoria.values());
    }
}
