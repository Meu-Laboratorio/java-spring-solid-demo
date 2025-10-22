package com.gusrubin.soliddemo.application.pagamento;

import com.gusrubin.soliddemo.domain.pagamento.model.Pagamento;

/**
 * @author Gustavo Rubin
 */
public interface PagamentoRepositoryPort {
  void salvar(Pagamento pagamento);
}
