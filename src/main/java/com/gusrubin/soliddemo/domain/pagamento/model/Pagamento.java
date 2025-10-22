package com.gusrubin.soliddemo.domain.pagamento.model;

import java.math.BigDecimal;

/**
 * @author Gustavo Rubin
 */
public class Pagamento {
  private String id;
  private BigDecimal valor;
  private MetodoPagamento metodo;

  public Pagamento(String id, BigDecimal valor, MetodoPagamento metodo) {
    this.id = id;
    this.valor = valor;
    this.metodo = metodo;
  }

  public String getId() {
    return id;
  }

  public BigDecimal getValor() {
    return valor;
  }

  public MetodoPagamento getMetodo() {
    return metodo;
  }
}
