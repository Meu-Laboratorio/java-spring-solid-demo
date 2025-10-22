package com.gusrubin.soliddemo.infrastructure.adapter.inbound;

import com.gusrubin.soliddemo.application.pagamento.ProcessarPagamentoUseCase;
import com.gusrubin.soliddemo.domain.pagamento.model.MetodoPagamento;
import com.gusrubin.soliddemo.domain.pagamento.model.Pagamento;
import java.math.BigDecimal;
import java.util.UUID;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author Gustavo Rubin
 */
@RestController
@RequestMapping("/pagamentos")
public class PagamentoController {

  private final ProcessarPagamentoUseCase processarPagamento;

  public PagamentoController(ProcessarPagamentoUseCase processarPagamento) {
    this.processarPagamento = processarPagamento;
  }

  @PostMapping
  public void criarPagamento(@RequestParam BigDecimal valor, @RequestParam MetodoPagamento metodo) {
    var pagamento = new Pagamento(UUID.randomUUID().toString(), valor, metodo);
    processarPagamento.processar(pagamento);
  }
}
