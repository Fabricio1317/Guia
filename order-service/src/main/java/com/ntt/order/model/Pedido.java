package com.ntt.order.model;

import java.math.BigDecimal;
import java.util.List;

public class Pedido {
    private Long id;
    private List<ItemPedido> itens;
    private BigDecimal total;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public List<ItemPedido> getItens() { return itens; }
    public void setItens(List<ItemPedido> itens) { this.itens = itens; }
    public BigDecimal getTotal() { return total; }
    public void setTotal(BigDecimal total) { this.total = total; }
}
