package com.gusrubin.soliddemo.infrastructure.adapter.outbound.pagamento;

import com.gusrubin.soliddemo.application.pagamento.PagamentoRepositoryPort;
import com.gusrubin.soliddemo.domain.pagamento.model.Pagamento;
import java.util.ArrayList;
import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;

/**
 * @author Gustavo Rubin
 */
@Slf4j
@Repository
public class PagamentoRepositoryPortMemoryAdapter implements PagamentoRepositoryPort {

  private final List<Pagamento> bancoEmMemoria = new ArrayList<>();

  @Override
  public void salvar(Pagamento pagamento) {
    bancoEmMemoria.add(pagamento);
    log.info("Pagamento salvo: {}", pagamento.getId());
  }
}
