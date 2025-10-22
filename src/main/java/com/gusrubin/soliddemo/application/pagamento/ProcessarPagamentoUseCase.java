package com.gusrubin.soliddemo.application.pagamento;

import com.gusrubin.soliddemo.domain.pagamento.model.Pagamento;

/**
 * @author Gustavo Rubin
 */
public interface ProcessarPagamentoUseCase {
  void processar(Pagamento pagamento);
}
